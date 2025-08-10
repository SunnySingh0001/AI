package com.ai.Spring.AI;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ai.image.ImageResponse;
import org.springframework.boot.context.properties.bind.DefaultValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.IOException;
import java.util.List;

public class GenAiController {

    private final ChatService chatService ;

    private final ImageService imageService ;

    private final RecipeService recipeService ;

    public GenAiController(ChatService chatService, ImageService imageService, RecipeService recipeService){
        this.chatService = chatService ;
        this.imageService = imageService;
        this.recipeService = recipeService;
    }

    @GetMapping("ask-ai")
    public String getResponse(@RequestParam String prompt){
          return chatService.getResponse(prompt);
    }

    @GetMapping("ask-ai-option")
    public String getResponseOption(@RequestParam String prompt){
       return chatService.getResponseOption(prompt);
    }

    @GetMapping("generate image")
    public List<String> generateImages(HttpServletResponse response,
                                       @RequestParam String prompt ,
                                        @RequestParam(defaultValue = "hd") String qualtiy ,
                                       @RequestParam(defaultValue = "1") int n ,
                                       @RequestParam(defaultValue = "1024") int height ,
                                       @RequestParam(defaultValue = "1024") int width
                                       ) throws IOException {
        ImageResponse imageResponse = imageService.generateImage(prompt , qualtiy , n , height , width);
        List<String> imageurl =  imageResponse.getResults().stream().map(result -> result.getOutput().getUrl()).toList();
       return imageurl ;
    }


    @GetMapping("recipe-creator")
    public String recipeCreator(
            @RequestParam String ingredienats ,
            @RequestParam(defaultValue = "any") String cuisione,
            @RequestParam(defaultValue = "") String dietaryRestrictions
            ) {
        return recipeService.createRecipe(ingredienats , cuisione , dietaryRestrictions);

    }



}
