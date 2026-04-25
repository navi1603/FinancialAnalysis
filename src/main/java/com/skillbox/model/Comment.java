package com.skillbox.model;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
public class Comment extends Field {
    private List<String> comments = new ArrayList<>();

    public void addComment (String comment) {
        comments.add(comment);
    }
}
