package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 佐证材料配置
 *
 * @author auto create
 * @since 1.0, 2026-11-24 10:10:45
 */
public class SupportingMaterial extends AlipayObject {

	private static final long serialVersionUID = 2843346231579482536L;

	/**
	 * 佐证材料开启时间，格式 yyyy-MM-dd HH:mm:ss
	 */
	@ApiField("gmt_start")
	private String gmtStart;

	/**
	 * 当前佐证材料系统标准名称
	 */
	@ApiField("material_name")
	private String materialName;

	/**
	 * 该材料在创单时是否必传。为 true 时创单前必须准备好该材料并随创单请求上传，否则订单会因该佐证规则未通过而受阻；为 false 时材料可选传（非必传）。
	 */
	@ApiField("material_required")
	private Boolean materialRequired;

	/**
	 * 当前佐证材料的类型
	 */
	@ApiField("material_type")
	private String materialType;

	/**
	 * 佐证材料的展示名称
	 */
	@ApiField("rule_name")
	private String ruleName;

	public String getGmtStart() {
		return this.gmtStart;
	}
	public void setGmtStart(String gmtStart) {
		this.gmtStart = gmtStart;
	}

	public String getMaterialName() {
		return this.materialName;
	}
	public void setMaterialName(String materialName) {
		this.materialName = materialName;
	}

	public Boolean getMaterialRequired() {
		return this.materialRequired;
	}
	public void setMaterialRequired(Boolean materialRequired) {
		this.materialRequired = materialRequired;
	}

	public String getMaterialType() {
		return this.materialType;
	}
	public void setMaterialType(String materialType) {
		this.materialType = materialType;
	}

	public String getRuleName() {
		return this.ruleName;
	}
	public void setRuleName(String ruleName) {
		this.ruleName = ruleName;
	}

}
