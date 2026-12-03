package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * AI付_通用资产上传
 *
 * @author auto create
 * @since 1.0, 2026-11-03 19:52:58
 */
public class AlipaySecurityAipayAssetUploadModel extends AlipayObject {

	private static final long serialVersionUID = 3436343619483831453L;

	/**
	 * null
	 */
	@ApiListField("keys")
	@ApiField("string")
	private List<String> keys;

	/**
	 * 业务场景，主要用于标识资产来源
	 */
	@ApiField("scene")
	private String scene;

	/**
	 * 资产类型，标识资产的类型
	 */
	@ApiField("type")
	private String type;

	/**
	 * null
	 */
	@ApiListField("values")
	@ApiField("string")
	private List<String> values;

	public List<String> getKeys() {
		return this.keys;
	}
	public void setKeys(List<String> keys) {
		this.keys = keys;
	}

	public String getScene() {
		return this.scene;
	}
	public void setScene(String scene) {
		this.scene = scene;
	}

	public String getType() {
		return this.type;
	}
	public void setType(String type) {
		this.type = type;
	}

	public List<String> getValues() {
		return this.values;
	}
	public void setValues(List<String> values) {
		this.values = values;
	}

}
