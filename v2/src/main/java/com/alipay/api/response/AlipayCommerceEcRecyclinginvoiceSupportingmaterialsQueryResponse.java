package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.SupportingMaterial;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: alipay.commerce.ec.recyclinginvoice.supportingmaterials.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-24 16:08:01
 */
public class AlipayCommerceEcRecyclinginvoiceSupportingmaterialsQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8118224352925719135L;

	/** 
	 * 佐证材料清单
	 */
	@ApiListField("supporting_material_list")
	@ApiField("supporting_material")
	private List<SupportingMaterial> supportingMaterialList;

	public void setSupportingMaterialList(List<SupportingMaterial> supportingMaterialList) {
		this.supportingMaterialList = supportingMaterialList;
	}
	public List<SupportingMaterial> getSupportingMaterialList( ) {
		return this.supportingMaterialList;
	}

}
