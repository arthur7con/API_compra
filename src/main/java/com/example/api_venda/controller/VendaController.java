package com.example.api_venda.controller;

import com.example.api_venda.model.Venda;
import com.example.api_venda.service.VendaService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendaController {

    private final VendaService vendaService;

    public VendaController(VendaService vendaService) {
        this.vendaService = vendaService;
    }

    // Criar nova venda
    @PostMapping
    public Venda criarVenda(@RequestBody Venda venda) {
        return vendaService.criarVenda(venda);
    }

    // Listar todas as vendas
    @GetMapping
    public List<Venda> listarVendas() {
        return vendaService.listarTodas();
    }

    // Buscar venda por ID
    @GetMapping("/{id}")
    public Venda buscarVenda(@PathVariable Long id) {
        return vendaService.buscarPorId(id);
    }

    // Relatório de vendedores
    @GetMapping("/relatorio")
    public List<?> relatorioVendedores(
            @RequestParam LocalDate inicio,
            @RequestParam LocalDate fim
    ) {
        return vendaService.relatorioVendedores(inicio, fim);
    }
}
