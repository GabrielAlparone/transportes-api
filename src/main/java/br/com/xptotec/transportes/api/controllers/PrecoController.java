
package br.com.xptotec.transportes.api.controllers;
import org.springframework.web.bind.annotation.*;
import br.com.xptotec.transportes.domain.entities.Onibus;
import br.com.xptotec.transportes.domain.services.PrecoService;

@RestController
@RequestMapping("/precos")
public class PrecoController {
 private final PrecoService service;
 public PrecoController(PrecoService s){ this.service=s; }

 @PostMapping("/calcular")
 public double calcular(@RequestBody Onibus o, @RequestParam boolean completo, @RequestParam int dias){
  double base=service.calcularPrecoBase(o);
  return service.aplicarDescontos(base, completo, dias);
 }
}
