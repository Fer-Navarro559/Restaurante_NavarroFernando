package com.example.demo.Services;

import com.example.demo.entities.*;

public interface MenuService extends BaseService<Menu, Long> {

    Menu agregarAlimento(Long menuId, Alimento alimento);

    Menu eliminarAlimento(Long menuId, Long alimentoId);
}
