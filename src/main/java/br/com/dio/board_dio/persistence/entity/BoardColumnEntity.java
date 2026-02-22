package br.com.dio.board_dio.persistence.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Data
public class BoardColumnEntity {

    private Long id;
    private String name;
    private int order;
    private br.com.dio.board_dio.persistence.entity.BoardColumnKindEnum kind;
    private br.com.dio.board_dio.persistence.entity.BoardEntity board = new br.com.dio.board_dio.persistence.entity.BoardEntity();
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<br.com.dio.board_dio.persistence.entity.CardEntity> cards = new ArrayList<>();

}
