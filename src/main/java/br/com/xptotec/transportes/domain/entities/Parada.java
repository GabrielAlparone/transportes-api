
package br.com.xptotec.transportes.domain.entities;
import jakarta.persistence.*; import lombok.Data;

@Entity @Data
public class Parada {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 private Long id;
 private String nome;
 private Integer kmDaOrigem;
 @ManyToOne private Rota rota;
}
