package com.saad.quizmvp1;

import com.google.firebase.firestore.PropertyName;

public class Question {
    private String question;
    private String choix1;
    private String choix2;
    private String choix3;
    private String choix4;
    private String reponse;
    private String imgUrl;

    public Question() {} // Needed for Firestore

    public Question(String question, String choix1, String choix2, String choix3, String choix4, String reponse, String imgUrl) {
        this.question = question;
        this.choix1 = choix1;
        this.choix2 = choix2;
        this.choix3 = choix3;
        this.choix4 = choix4;
        this.reponse = reponse;
        this.imgUrl = imgUrl;
    }

    @PropertyName("question")
    public String getQuestion() { return question; }
    @PropertyName("question")
    public void setQuestion(String question) { this.question = question; }

    @PropertyName("choix1")
    public String getChoix1() { return choix1; }
    @PropertyName("choix1")
    public void setChoix1(String choix1) { this.choix1 = choix1; }

    @PropertyName("choix2")
    public String getChoix2() { return choix2; }
    @PropertyName("choix2")
    public void setChoix2(String choix2) { this.choix2 = choix2; }

    @PropertyName("choix3")
    public String getChoix3() { return choix3; }
    @PropertyName("choix3")
    public void setChoix3(String choix3) { this.choix3 = choix3; }

    @PropertyName("choix4")
    public String getChoix4() { return choix4; }
    @PropertyName("choix4")
    public void setChoix4(String choix4) { this.choix4 = choix4; }

    @PropertyName("reponse")
    public String getReponse() { return reponse; }
    @PropertyName("reponse")
    public void setReponse(String reponse) { this.reponse = reponse; }

    @PropertyName("imgUrl")
    public String getImgUrl() { return imgUrl; }
    @PropertyName("imgUrl")
    public void setImgUrl(String imgUrl) { this.imgUrl = imgUrl; }
}