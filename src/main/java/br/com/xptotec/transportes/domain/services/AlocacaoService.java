
package br.com.xptotec.transportes.domain.services;
import org.springframework.stereotype.Service;
import br.com.xptotec.transportes.domain.entities.Onibus;

@Service
public class AlocacaoService {
 public boolean podeAlocar(Onibus o, int qtd){
  return qtd <= o.getCapacidade();
 }
}
