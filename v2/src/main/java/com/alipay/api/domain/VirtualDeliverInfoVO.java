package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 虚拟履约账户信息
 *
 * @author auto create
 * @since 1.0, 2026-11-06 14:48:29
 */
public class VirtualDeliverInfoVO extends AlipayObject {

	private static final long serialVersionUID = 3338433323388149812L;

	/**
	 * 虚拟履约方式
	 */
	@ApiField("virtual_deliver_method")
	private String virtualDeliverMethod;

	/**
	 * 虚拟履约子方式编码
	 */
	@ApiField("virtual_deliver_sub_method")
	private String virtualDeliverSubMethod;

	/**
	 * 虚拟履约子方式描述
	 */
	@ApiField("virtual_deliver_sub_method_description")
	private String virtualDeliverSubMethodDescription;

	/**
	 * 虚拟履约值,即用户填写的账号
	 */
	@ApiField("virtual_deliver_value")
	private String virtualDeliverValue;

	public String getVirtualDeliverMethod() {
		return this.virtualDeliverMethod;
	}
	public void setVirtualDeliverMethod(String virtualDeliverMethod) {
		this.virtualDeliverMethod = virtualDeliverMethod;
	}

	public String getVirtualDeliverSubMethod() {
		return this.virtualDeliverSubMethod;
	}
	public void setVirtualDeliverSubMethod(String virtualDeliverSubMethod) {
		this.virtualDeliverSubMethod = virtualDeliverSubMethod;
	}

	public String getVirtualDeliverSubMethodDescription() {
		return this.virtualDeliverSubMethodDescription;
	}
	public void setVirtualDeliverSubMethodDescription(String virtualDeliverSubMethodDescription) {
		this.virtualDeliverSubMethodDescription = virtualDeliverSubMethodDescription;
	}

	public String getVirtualDeliverValue() {
		return this.virtualDeliverValue;
	}
	public void setVirtualDeliverValue(String virtualDeliverValue) {
		this.virtualDeliverValue = virtualDeliverValue;
	}

}
