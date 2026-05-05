package com.qsp.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeInputDto {
	private String name;
	private Integer yoe;
	private Integer salary;
	private String address;
}
