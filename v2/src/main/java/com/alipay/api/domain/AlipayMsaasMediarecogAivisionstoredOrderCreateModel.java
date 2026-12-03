package com.alipay.api.domain;

import java.util.List;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;

/**
 * 云值守订单初始化
 *
 * @author auto create
 * @since 1.0, 2026-11-23 19:57:58
 */
public class AlipayMsaasMediarecogAivisionstoredOrderCreateModel extends AlipayObject {

	private static final long serialVersionUID = 8482715434383486739L;

	/**
	 * null
	 */
	@ApiListField("camera_infos")
	@ApiField("a_i_retail_camera_info")
	private List<AIRetailCameraInfo> cameraInfos;

	/**
	 * 摄像头云端token
	 */
	@ApiField("camera_token")
	private AIRetailCameraToken cameraToken;

	/**
	 * 设备sn,适用于有终端设备的情况
	 */
	@ApiField("device_sn")
	private String deviceSn;

	/**
	 * 支付宝开放平台申请的isv_pid信息
	 */
	@ApiField("isv_pid")
	private String isvPid;

	/**
	 * 门店唯一id
	 */
	@ApiField("shop_pid")
	private String shopPid;

	public List<AIRetailCameraInfo> getCameraInfos() {
		return this.cameraInfos;
	}
	public void setCameraInfos(List<AIRetailCameraInfo> cameraInfos) {
		this.cameraInfos = cameraInfos;
	}

	public AIRetailCameraToken getCameraToken() {
		return this.cameraToken;
	}
	public void setCameraToken(AIRetailCameraToken cameraToken) {
		this.cameraToken = cameraToken;
	}

	public String getDeviceSn() {
		return this.deviceSn;
	}
	public void setDeviceSn(String deviceSn) {
		this.deviceSn = deviceSn;
	}

	public String getIsvPid() {
		return this.isvPid;
	}
	public void setIsvPid(String isvPid) {
		this.isvPid = isvPid;
	}

	public String getShopPid() {
		return this.shopPid;
	}
	public void setShopPid(String shopPid) {
		this.shopPid = shopPid;
	}

}
