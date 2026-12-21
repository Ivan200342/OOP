package org.skepro.article;

public interface Searchable {
     String searchTerm();
     String typeContent();
     default String getStringRepresentation(){
         return searchTerm() + " - " + typeContent();
     }
}

