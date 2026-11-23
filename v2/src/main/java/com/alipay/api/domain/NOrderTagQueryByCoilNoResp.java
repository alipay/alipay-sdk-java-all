package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 根据编号查询线圈信息返回值
 *
 * @author auto create
 * @since 1.0, 2026-10-29 15:00:22
 */
public class NOrderTagQueryByCoilNoResp extends AlipayObject {

	private static final long serialVersionUID = 6363716139259393294L;

	/**
	 * 线圈绑定状态
	 */
	@ApiField("bind_status")
	private String bindStatus;

	/**
	 * 线圈编号
	 */
	@ApiField("coil_no")
	private String coilNo;

	/**
	 * 点位id
	 */
	@ApiField("position_id")
	private String positionId;

	/**
	 * 碰一下跳转的页面链接
	 */
	@ApiField("qr_code_url")
	private String qrCodeUrl;

	/**
	 * 绑定链接
	 */
	@ApiField("route_url")
	private String routeUrl;

	public String getBindStatus() {
		return this.bindStatus;
	}
	public void setBindStatus(String bindStatus) {
		this.bindStatus = bindStatus;
	}

	public String getCoilNo() {
		return this.coilNo;
	}
	public void setCoilNo(String coilNo) {
		this.coilNo = coilNo;
	}

	public String getPositionId() {
		return this.positionId;
	}
	public void setPositionId(String positionId) {
		this.positionId = positionId;
	}

	public String getQrCodeUrl() {
		return this.qrCodeUrl;
	}
	public void setQrCodeUrl(String qrCodeUrl) {
		this.qrCodeUrl = qrCodeUrl;
	}

	public String getRouteUrl() {
		return this.routeUrl;
	}
	public void setRouteUrl(String routeUrl) {
		this.routeUrl = routeUrl;
	}

}
