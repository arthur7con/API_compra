package com.example.api_venda.service;

import com.example.api_venda.model.Venda;
import com.example.api_venda.repository.VendaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;

    public VendaService(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    // Criar venda
    public Venda criarVenda(Venda venda) {
        return vendaRepository.save(venda);
    }

    // Listar todas as vendas
    public List<Venda> listarTodas() {
        return vendaRepository.findAll();
    }

    // Buscar venda por ID
    public Venda buscarPorId(Long id) {
        return vendaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venda não encontrada"));
    }

    // Relatório de vendedores
    public List<Map<String, Object>> relatorioVendedores(LocalDate inicio, LocalDate fim) {

        List<Venda> vendas = vendaRepository.findByDataVendaBetween(inicio, fim);

        Map<Long, List<Venda>> agrupadoPorVendedor = new HashMap<>();

        for (Venda v : vendas) {
            agrupadoPorVendedor
                    .computeIfAbsent(v.getVendedorId(), k -> new ArrayList<>())
                    .add(v);
        }

        List<Map<String, Object>> resultado = new ArrayList<>();

        long dias = ChronoUnit.DAYS.between(inicio, fim) + 1;

        for (Map.Entry<Long, List<Venda>> entry : agrupadoPorVendedor.entrySet()) {

            Long vendedorId = entry.getKey();
            List<Venda> listaVendas = entry.getValue();

            double total = listaVendas.stream()
                    .mapToDouble(Venda::getValor)
                    .sum();

            String nome = listaVendas.get(0).getNomeVendedor();
            double mediaDiaria = total / dias;

            Map<String, Object> item = new HashMap<>();
            item.put("nome", nome);
            item.put("totalVendas", total);
            item.put("mediaDiaria", mediaDiaria);

            resultado.add(item);
        }

        return resultado;
    }
}
