package com.saad.quizmvp1;

public class Question {
    private String question;
    private String rep1;
    private String rep2;
    private String rep3;
    private String rep4;
    private String reponse;

    public Question() {} // Needed for Firestore

    public Question(String question, String rep1, String rep2, String rep3, String rep4, String reponse) {
        this.question = question;
        this.rep1 = rep1;
        this.rep2 = rep2;
        this.rep3 = rep3;
        this.rep4 = rep4;
        this.reponse = reponse;
    }

    public String getQuestion() { return question; }
    public String getRep1() { return rep1; }
    public String getRep2() { return rep2; }
    public String getRep3() { return rep3; }
    public String getRep4() { return rep4; }
    public String getReponse() { return reponse; }
}