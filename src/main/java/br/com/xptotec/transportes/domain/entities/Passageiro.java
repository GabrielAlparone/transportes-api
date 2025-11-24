
package br.com.xptotec.transportes.domain.entities;
import jakarta.persistence.*; import lombok.Data;

@Entity @Data
public class Passageiro {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String nome;
 private String documento;
}
