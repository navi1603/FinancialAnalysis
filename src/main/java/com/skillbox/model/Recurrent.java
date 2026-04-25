package com.skillbox.model;

import com.skillbox.enums.Frequency;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Recurrent extends Field {
    private Frequency recurrentFrequency;
    private long count;

    public Recurrent(Frequency recurrentFrequency, long count) {
        this.recurrentFrequency = recurrentFrequency;
        this.count = count;
    }
}
