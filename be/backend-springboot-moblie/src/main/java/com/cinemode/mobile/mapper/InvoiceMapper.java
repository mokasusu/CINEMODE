package com.cinemode.mobile.mapper;

import com.cinemode.mobile.dto.response.InvoiceResponse;
import com.cinemode.mobile.entity.FoodInvoice;
import com.cinemode.mobile.entity.SeatType;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InvoiceMapper {

    InvoiceResponse.GheResponse toGheResponse(SeatType seat);

//    @Mapping(target = "foodId", source = "maFoodItem")
//    @Mapping(target = "tenDoAn", source = "tenFoodItem")
//    @Mapping(target = "gia", source = "gia")
//    @Mapping(target = "thanhTien", expression = "java(food.getDoAn().getGia() * food.getSoLuong())")
//    InvoiceResponse.DoAnResponse toDoAnResponse(FoodInvoice food);
}
