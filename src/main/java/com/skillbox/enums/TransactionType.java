package com.skillbox.enums;

import com.skillbox.model.Comment;
import com.skillbox.model.Field;
import com.skillbox.model.ForignCurrency;
import com.skillbox.model.Recurrent;

public enum TransactionType {
    REGULAR("Regular") {
        @Override
        public Field getFields() {
            return null;
        }

        @Override
        public void setFields(Field field) {

        }
    },
    TAXABLE("Taxable") {
        ForignCurrency forignCurrency = new ForignCurrency();

        @Override
        public Field getFields() {
            return forignCurrency;
        }

        @Override
        public void setFields(Field field) {
            ForignCurrency forignCurrency = (ForignCurrency) field;
            forignCurrency.setExchangeRate(((ForignCurrency) field).getExchangeRate());
        }
    },
    RECURRENT("Recurrent") {
        Recurrent recurrent = new Recurrent();

        @Override
        public Field getFields() {
            return recurrent;
        }

        @Override
        public void setFields(Field field) {
            Recurrent recurrent = (Recurrent) field;
            recurrent.setRecurrentFrequency(recurrent.getRecurrentFrequency());
            recurrent.setCount(recurrent.getCount());
        }
    },
    FOREIGNCURRENCY("ForeignCurrency") {
        ForignCurrency forignCurrency = new ForignCurrency();

        @Override
        public Field getFields() {
            return forignCurrency;
        }

        @Override
        public void setFields(Field field) {
            ForignCurrency forignCurrency = (ForignCurrency) field;
            forignCurrency.setExchangeRate(((ForignCurrency) field).getExchangeRate());
        }
    },
    COMMENTABLE("Commentable") {
        Comment comment = new Comment();

        @Override
        public Field getFields() {
            return comment;
        }

        @Override
        public void setFields(Field field) {
            Comment comment = (Comment) field;
            comment.setComments(comment.getComments());
        }
    };

    private final String name;

    TransactionType(String name) {
        this.name = name;
    }

    public abstract Field getFields();

    public abstract void setFields(Field field);

    public static TransactionType valueOfIgnoreCase(String name) {
        return valueOf(name.toUpperCase());
    }

    public String getName() {
        return name;
    }
}
