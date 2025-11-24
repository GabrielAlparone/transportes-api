
package br.com.xptotec.transportes.domain.services;
import org.springframework.stereotype.Service;
import br.com.xptotec.transportes.domain.entities.Onibus;

@Service
public class OnibusService {
 public boolean precisaRevisao(Onibus o){
  return (o.getKmAtual() - o.getKmUltimaRevisao()) >= 10000;
 }
}
