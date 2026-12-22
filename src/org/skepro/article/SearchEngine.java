package org.skepro.article;

import org.skepro.article.skyshop.ProductBasket;

public class SearchEngine {
 private final Searchable[] searchables;

    public SearchEngine(int size) {
        this.searchables = new Searchable[size];
    }
    public Searchable[] search(String request) {
        Searchable[] results = new Searchable[5];
        int count = 0;

        for (Searchable i : searchables) {
            if (i != null && i.searchTerm() != null) {
                if (i.searchTerm().contains(request)) {
                    results[count] = i;
                    count++;
                    if (count == 5) {
                        break;
                    }
                }
            }
        }
        return results;
    }
    public void add(Searchable item) {
        for (int i = 0; i < searchables.length; i++) {
            if (searchables[i] == null) {
                searchables[i] = item;
                return;
            }
        }
    }


}
