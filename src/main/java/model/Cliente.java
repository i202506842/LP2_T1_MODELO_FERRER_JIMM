package model;

import javax.annotation.processing.Generated;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "tbl_Cliente")
@Getter
@Setter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)

public class Cliente {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_Cliente")
	@EqualsAndHashCode.Include
	private Integer idCliente;
	
	@Column(name = "razon_social")
	private String razonSocial; 
	
	@Column(name = "ruc")
	private String ruc;
	
	public String toString() {
		return razonSocial;
		}
	
}
