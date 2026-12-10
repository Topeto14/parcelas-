package com.daw.parcelas.service;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.repository.ParcelaRepository;
import com.daw.parcelas.repository.ProduccionRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ParcelaServiceImpl implements ParcelaService {

    private final ParcelaRepository parcelaRepository;
    private final SensorRepository sensorRepository;
    private final ProduccionRepository produccionRepository;

    public ParcelaServiceImpl(ParcelaRepository parcelaRepository,
                              SensorRepository sensorRepository,
                              ProduccionRepository produccionRepository) {
        this.parcelaRepository = parcelaRepository;
        this.sensorRepository = sensorRepository;
        this.produccionRepository = produccionRepository;
    }

    @Override
    public List<Parcela> listarTodas() {
        return parcelaRepository.findAllByOrderByNombreAsc();
    }

    @Override
    public Parcela buscarPorId(Long id) {
        return parcelaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe la parcela con id " + id));
    }

    @Override
    @Transactional
    public Parcela guardar(Parcela parcela) {
        return parcelaRepository.save(parcela);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        Parcela parcela = buscarPorId(id);
        long sensores = sensorRepository.countByParcelaId(id);
        long producciones = produccionRepository.countByParcelaId(id);
        if (sensores > 0 || producciones > 0) {
            throw new IllegalStateException(
                    "No se puede eliminar «%s»: tiene %d sensor(es) y %d producción(es) asociados"
                            .formatted(parcela.getNombre(), sensores, producciones));
        }
        parcelaRepository.delete(parcela);
    }

    @Override
    public long contar() {
        return parcelaRepository.count();
    }

    @Override
    public double superficieTotal() {
        return parcelaRepository.sumarSuperficieTotal();
    }

    @Override
    public List<Parcela> buscarPorTipoCultivo(TipoCultivo tipoCultivo) {
        return parcelaRepository.findByTipoCultivo(tipoCultivo);
    }

    @Override
    public List<Parcela> buscar(String texto, TipoCultivo cultivo) {
        String q = (texto == null) ? null : texto.trim();
        return parcelaRepository.buscar(q, cultivo);
    }
}