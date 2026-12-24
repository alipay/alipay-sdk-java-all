package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.InsPetProfile;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.ins.pet.userprofile.batchquery response.
 * 
 * @author auto create
 * @since 1.0, 2026-12-18 17:48:06
 */
public class AlipayInsPetUserprofileBatchqueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 2615351181682244599L;

	/** 
	 * null
	 */
	@ApiListField("pet_list")
	@ApiField("ins_pet_profile")
	private List<InsPetProfile> petList;

	public void setPetList(List<InsPetProfile> petList) {
		this.petList = petList;
	}
	public List<InsPetProfile> getPetList( ) {
		return this.petList;
	}

}
