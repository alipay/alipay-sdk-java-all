package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:53
 */
public class RegisterItemInfo extends AlipayObject {

	private static final long serialVersionUID = 8676392477992215831L;

	/**
	 * 1:生效 0:失效
	 */
	@ApiField("enabled")
	private String enabled;

	/**
	 * 字典项编码，用于标识当前字典类别下的业务选项。
	 */
	@ApiField("item_code")
	private String itemCode;

	/**
	 * 扩展属性
	 */
	@ApiField("item_prop")
	private String itemProp;

	/**
	 * 字典项展示名称。
	 */
	@ApiField("label")
	private String label;

	/**
	 * 父级字典项编码，用于关联上一级字典项的item_code；无父级的顶级字典项可不返回。
	 */
	@ApiField("parent_code")
	private String parentCode;

	/**
	 * 排序
	 */
	@ApiField("sort")
	private String sort;

	public String getEnabled() {
		return this.enabled;
	}
	public void setEnabled(String enabled) {
		this.enabled = enabled;
	}

	public String getItemCode() {
		return this.itemCode;
	}
	public void setItemCode(String itemCode) {
		this.itemCode = itemCode;
	}

	public String getItemProp() {
		return this.itemProp;
	}
	public void setItemProp(String itemProp) {
		this.itemProp = itemProp;
	}

	public String getLabel() {
		return this.label;
	}
	public void setLabel(String label) {
		this.label = label;
	}

	public String getParentCode() {
		return this.parentCode;
	}
	public void setParentCode(String parentCode) {
		this.parentCode = parentCode;
	}

	public String getSort() {
		return this.sort;
	}
	public void setSort(String sort) {
		this.sort = sort;
	}

}
