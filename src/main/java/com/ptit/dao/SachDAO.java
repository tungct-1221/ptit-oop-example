package com.ptit.dao;

import com.ptit.model.Sach;
import java.util.List;

public interface SachDAO {
    List<Sach> findAll();
    Sach findById(String maSach);
    boolean insert(Sach sach) throws Exception;
    boolean update(Sach sach);
    boolean delete(String maSach);
}
