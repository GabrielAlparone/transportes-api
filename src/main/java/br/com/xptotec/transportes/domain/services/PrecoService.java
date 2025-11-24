
package br.com.xptotec.transportes.domain.services;
import org.springframework.stereotype.Service;
import br.com.xptotec.transportes.domain.entities.Onibus;

@Service
public class PrecoService {
 public double calcularPrecoBase(Onibus o){
  return switch(o.getTipo()){
   case LEITO -> 350.0;
   case SEMI_LEITO -> 280.0;
   case EXECUTIVO -> 200.0;
  };
 }
 public double aplicarDescontos(double preco, boolean percursoCompleto, int dias){
  if(percursoCompleto) preco*=0.9;
  if(dias>=30)preco*=0.85;
  else if(dias>=15)preco*=0.90;
  else if(dias>=7)preco*=0.95;
  return preco;
 }
}
