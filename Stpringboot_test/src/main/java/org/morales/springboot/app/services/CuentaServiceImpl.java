package org.morales.springboot.app.services;

import org.morales.springboot.app.models.Banco;
import org.morales.springboot.app.models.Cuenta;
import org.morales.springboot.app.repositories.BancoRepositrory;
import org.morales.springboot.app.repositories.CuentaRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CuentaServiceImpl implements  CuentaService{
    private CuentaRepository cuentaRepository;
    private BancoRepositrory bancoRepositrory;

    public CuentaServiceImpl(CuentaRepository cuentaRepository, BancoRepositrory bancoRepositrory) {
        this.cuentaRepository = cuentaRepository;
        this.bancoRepositrory = bancoRepositrory;
    }

    @Override
    public Cuenta findByaId(Long id) {
        return cuentaRepository.findById(id);
    }

    @Override
    public int revisarTotalTransferencia(Long bancoId) {
        Banco banco = bancoRepositrory.findById(bancoId);
        return banco.getTotalTransferecnia();
    }

    @Override
    public BigDecimal revisarSaldo(Long cuentaId) {
        Cuenta cuenta = cuentaRepository.findById(cuentaId);
        return cuenta.getSaldo();
    }

    @Override
    public void transferir(Long numCuentaOrigen, Long numCuentaDestino, BigDecimal monto,
                           Long bancoId) {

        Cuenta cuentaOrigen = cuentaRepository.findById(numCuentaOrigen);
        cuentaOrigen.debito(monto);
        cuentaRepository.update(cuentaOrigen);

        Cuenta cuentaDestino = cuentaRepository.findById(numCuentaDestino);
        cuentaDestino.credito(monto);
        cuentaRepository.update(cuentaDestino);

        Banco banco = bancoRepositrory.findById(bancoId);
        int totalTransferencias = banco.getTotalTransferecnia();
        banco.setTotalTransferecnia(++totalTransferencias);
        bancoRepositrory.update(banco);
    }
}
