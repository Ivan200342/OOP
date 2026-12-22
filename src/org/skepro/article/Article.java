package org.skepro.article;

public final class Article implements Searchable {
    private final String titleArticle;
    private final String textArticle;

    public Article(String titleArticle, String textArticle) {
        this.titleArticle = titleArticle;
        this.textArticle = textArticle;
    }
    public String getTitleArticle() {
        return titleArticle;
    }
    public String getTextArticle() {
        return textArticle;
    }

    public String toString(){
         return "Название статьи " + titleArticle + System.lineSeparator() + "Текст статьи " + textArticle;
    }
    @Override
    public String searchTerm(){
        return titleArticle + " " + textArticle;
    }
    @Override
    public String typeContent(){
        return "ARTICLE";
    }
    @Override
    public String getStringRepresentation(){
        return toString() + " - " + typeContent();
    }


}
