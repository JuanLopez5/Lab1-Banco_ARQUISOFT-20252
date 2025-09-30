package com.udea.lab120252.mapper;

import com.udea.lab120252.DTO.TransactionDTO;
import com.udea.lab120252.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface TransactionMapper {
    TransactionMapper INSTANCE = Mappers.getMapper(TransactionMapper.class);
    TransactionDTO toDTO(Transaction transaction);

}
