package com.daw.parcelas.service;
import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.repository.ParcelaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
import java.util.Locale;

@Service
public class ParcelaServiceImpl implements ParcelaService{

    private final ParcelaRepository parcelaRepository;
    public ParcelaServiceImpl(ParcelaRepository parcelaRepository) {
        this.parcelaRepository = parcelaRepository;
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
    public Parcela guardar(Parcela parcela) {
        return parcelaRepository.save(parcela);
    }

    @Override
    public void eliminar(Long id) {
        parcelaRepository.deleteById(id);
    }

    @Override
    public double superficieTotal() {
        return parcelaRepository.findAll()
                .stream()
                .mapToDouble(p -> p.getSuperficie())
                .sum();
    }


    @Override
    public List<Parcela> buscarPorTipoCultivo(TipoCultivo tipoCultivo) {
        return parcelaRepository.findByTipoCultivo(tipoCultivo);
    }

    @Override
    public List<Parcela> buscar(String texto, TipoCultivo cultivo) {
        String busqueda = texto == null
                ? ""
                : texto.trim().toLowerCase(Locale.ROOT);

        return parcelaRepository.findAllByOrderByNombreAsc()
                .stream()
                .filter(parcela ->
                        busqueda.isEmpty()
                                || (parcela.getNombre() != null
                                && parcela.getNombre()
                                .toLowerCase(Locale.ROOT)
                                .contains(busqueda))
                                || (parcela.getUbicacion() != null
                                && parcela.getUbicacion()
                                .toLowerCase(Locale.ROOT)
                                .contains(busqueda)))
                .filter(parcela ->
                        cultivo == null
                                || parcela.getTipoCultivo() == cultivo)
                .toList();
    }

    @Override
    public long contar() {
        return parcelaRepository.count();
    }
}
