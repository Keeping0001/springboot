package com.example.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domin.Book;

public interface IBookService extends IService<Book> {

    IPage<Book> getBookPage(int currentPage, int pageSize);
}
