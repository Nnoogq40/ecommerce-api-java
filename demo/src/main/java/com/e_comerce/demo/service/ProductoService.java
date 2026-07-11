package com.e_comerce.demo.service;

import com.e_comerce.demo.model.Producto;
import com.e_comerce.demo.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class ProductoService {

        @Autowired
        private ProductoRepository repository;

        public List<Producto> obtenerTodos() {
            return repository.findAll();
        }

        public Producto guardar(Producto producto) {
            return repository.save(producto);
        }
    }

