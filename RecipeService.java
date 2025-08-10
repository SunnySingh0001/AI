package com.ai.Spring.AI;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.ChatOptions;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;


@Service
public class RecipeService {


 //   private static final Logger log = LoggerFactory.getLogger(RecipeService.class);
    private final ChatModel chatModel ;

    public RecipeService(ChatModel chatModel){
        this.chatModel = chatModel ;
    }

    public String createRecipe(
            String ingredienats ,
            String cuisione ,
            String  dietaryRestrictions){
            var template = """
                    I want to create a recipe using the following ingredients {ingredienats} .
                    The cuisine type is {cuisione} .
                     Please consider the following dietary restrictions: {dietaryRestrictions} . 
                     Please provide me with detailed recipe including title , list of ingredienats , and cokking instructions""" ;

        PromptTemplate promptTemplate = new PromptTemplate(template);
        Map<String , Object> params = Map.of(
              "ingredienats" , ingredienats ,
                "cuisione" , cuisione ,
                "dietaryRestrictions" , dietaryRestrictions
        ) ;

       Prompt prompt = promptTemplate.create(params);
       return chatModel.call(prompt).getResult().getOutput().getText();



    }



}
