package com.terrabovino.backend.model;

import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RolPermisoId implements Serializable {
	private Long rolId;
	private Long permisoId;

	private static final long serialVersionUID = 1L;

}
