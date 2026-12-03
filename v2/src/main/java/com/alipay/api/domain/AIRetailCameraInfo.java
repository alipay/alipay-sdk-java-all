package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * null
 *
 * @author auto create
 * @since 1.0, 2026-11-23 19:57:58
 */
public class AIRetailCameraInfo extends AlipayObject {

	private static final long serialVersionUID = 1844536892983826665L;

	/**
	 * 门店摄像头唯一编号,支持带channel_id的定义,按冒号间隔
	 */
	@ApiField("camera_id")
	private String cameraId;

	/**
	 * 门店的摄像头名字
	 */
	@ApiField("camera_name")
	private String cameraName;

	/**
	 * 摄像头密码,用于客户端拉流
	 */
	@ApiField("camera_password")
	private String cameraPassword;

	/**
	 * 摄像头厂商标记
	 */
	@ApiField("camera_type")
	private String cameraType;

	/**
	 * 摄像头视频编码格式
	 */
	@ApiField("codec_type")
	private String codecType;

	/**
	 * 摄像头ip地址
	 */
	@ApiField("ip")
	private String ip;

	/**
	 * 是否为关键摄像头
	 */
	@ApiField("main")
	private Boolean main;

	public String getCameraId() {
		return this.cameraId;
	}
	public void setCameraId(String cameraId) {
		this.cameraId = cameraId;
	}

	public String getCameraName() {
		return this.cameraName;
	}
	public void setCameraName(String cameraName) {
		this.cameraName = cameraName;
	}

	public String getCameraPassword() {
		return this.cameraPassword;
	}
	public void setCameraPassword(String cameraPassword) {
		this.cameraPassword = cameraPassword;
	}

	public String getCameraType() {
		return this.cameraType;
	}
	public void setCameraType(String cameraType) {
		this.cameraType = cameraType;
	}

	public String getCodecType() {
		return this.codecType;
	}
	public void setCodecType(String codecType) {
		this.codecType = codecType;
	}

	public String getIp() {
		return this.ip;
	}
	public void setIp(String ip) {
		this.ip = ip;
	}

	public Boolean getMain() {
		return this.main;
	}
	public void setMain(Boolean main) {
		this.main = main;
	}

}
