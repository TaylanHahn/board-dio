package br.com.dio.board_dio.dto;

import br.com.dio.board_dio.persistence.entity.BoardColumnKindEnum;

public record BoardColumnInfoDTO(Long id, int order, BoardColumnKindEnum kind) {
}
