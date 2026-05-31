package com.example.demo.Services;

import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;
    private final AlimentoRepository alimentoRepository;

    public MenuServiceImpl(MenuRepository menuRepository,
                           AlimentoRepository alimentoRepository) {
        this.menuRepository     = menuRepository;
        this.alimentoRepository = alimentoRepository;
    }

    @Override
    public Menu guardar(Menu menu) {
        return menuRepository.save(menu);
    }

    @Override
    public Menu buscarPorId(Long id) {
        return menuRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Menú no encontrado con id: " + id));
    }

    @Override
    public List<Menu> listarTodos() {
        return menuRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    public Menu agregarAlimento(Long menuId, Alimento alimento) {
        Menu menu = buscarPorId(menuId);
        Alimento guardado = alimentoRepository.save(alimento);
        menu.getAlimentos().add(guardado);
        return menuRepository.save(menu);
    }

    @Override
    public Menu eliminarAlimento(Long menuId, Long alimentoId) {
        Menu menu = buscarPorId(menuId);
        menu.getAlimentos().removeIf(a -> a.getId().equals(alimentoId));
        return menuRepository.save(menu);
    }
}
