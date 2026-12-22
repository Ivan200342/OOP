package org.skepro.article;

import java.nio.charset.Charset;

public interface Searchable {
     String searchTerm();
     String typeContent();
     default String getStringRepresentation(){
         return searchTerm() + " - " + typeContent();
     }

}

