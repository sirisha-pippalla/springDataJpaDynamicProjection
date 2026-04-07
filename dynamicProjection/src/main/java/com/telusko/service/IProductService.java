package com.telusko.service;


import com.telusko.view.View;

import java.util.List;

public interface IProductService {
    <T extends View>List<T>searchByPriceLessThan(Double price, Class<T>cls);

}
