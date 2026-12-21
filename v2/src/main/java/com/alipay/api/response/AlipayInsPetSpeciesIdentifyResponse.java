package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.InsPetSpeciesData;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.pet.species.identify response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:41:58
 */
public class AlipayInsPetSpeciesIdentifyResponse extends AlipayResponse {

	private static final long serialVersionUID = 7294727731918579742L;

	/** 
	 * null
	 */
	@ApiListField("pet_species_list")
	@ApiField("ins_pet_species_data")
	private List<InsPetSpeciesData> petSpeciesList;

	public void setPetSpeciesList(List<InsPetSpeciesData> petSpeciesList) {
		this.petSpeciesList = petSpeciesList;
	}
	public List<InsPetSpeciesData> getPetSpeciesList( ) {
		return this.petSpeciesList;
	}

}
