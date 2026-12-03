package com.alipay.api.domain;

import com.alipay.api.AlipayObject;
import com.alipay.api.internal.mapping.ApiField;

/**
 * 挂号订单操作按钮信息；对应代码 RegisterButtonModel，用于原挂号OpenAPI私有强引用。
 *
 * @author auto create
 * @since 1.0, 2026-11-20 18:44:51
 */
public class MedicalRegisterButtonInfo extends AlipayObject {

	private static final long serialVersionUID = 8374513385315743593L;

	/**
	 * 按钮英文名
	 */
	@ApiField("button_code")
	private String buttonCode;

	/**
	 * 原 JSONObject 对象。联系医院策略以 phoneNumber 键填充 String 列表；平台字段 phone_number 对应原业务键 phoneNumber。
	 */
	@ApiField("button_ext_info")
	private MedicalRegisterButtonExtInfo buttonExtInfo;

	/**
	 * 按钮扩展信息模型, 保证向前兼容，新增字段
	 */
	@ApiField("button_ext_info_model")
	private MedicalRegisterButtonExtInfo buttonExtInfoModel;

	/**
	 * 按钮顺序
	 */
	@ApiField("button_order")
	private String buttonOrder;

	/**
	 * 按钮弹框模型, 保证向前兼容，新增字段
	 */
	@ApiField("button_pop_info_model")
	private MedicalRegisterButtonPopInfo buttonPopInfoModel;

	/**
	 * 原 JSONObject 对象。常规路径包含 position、title、content、cancelButtonText、confirmButtonText；content 已替换 hospitalPhone 占位符。多语言处理路径从 buttonPopInfoModel 序列化回填，可另含 hospitalPhone；内部字段均可选。平台使用 snake_case，对应 Java/JSON 原 camelCase 键。
	 */
	@ApiField("button_pop_up")
	private MedicalRegisterButtonPopInfo buttonPopUp;

	/**
	 * 高亮-HIGH_LIGHT，置灰-GRAY_OUT，缕空-HOLLOWED_OUT；取值以平台枚举属性中列出的代码为准。
	 */
	@ApiField("button_style")
	private String buttonStyle;

	/**
	 * 按钮文案
	 */
	@ApiField("button_text")
	private String buttonText;

	/**
	 * 按钮上方气泡提示
	 */
	@ApiField("button_tips")
	private String buttonTips;

	/**
	 * 按钮跳转链接（主要针对L2模式跳转）
	 */
	@ApiField("button_url")
	private String buttonUrl;

	/**
	 * 按钮跳转参数（主要针对L1模式）
	 */
	@ApiField("button_url_json")
	private String buttonUrlJson;

	public String getButtonCode() {
		return this.buttonCode;
	}
	public void setButtonCode(String buttonCode) {
		this.buttonCode = buttonCode;
	}

	public MedicalRegisterButtonExtInfo getButtonExtInfo() {
		return this.buttonExtInfo;
	}
	public void setButtonExtInfo(MedicalRegisterButtonExtInfo buttonExtInfo) {
		this.buttonExtInfo = buttonExtInfo;
	}

	public MedicalRegisterButtonExtInfo getButtonExtInfoModel() {
		return this.buttonExtInfoModel;
	}
	public void setButtonExtInfoModel(MedicalRegisterButtonExtInfo buttonExtInfoModel) {
		this.buttonExtInfoModel = buttonExtInfoModel;
	}

	public String getButtonOrder() {
		return this.buttonOrder;
	}
	public void setButtonOrder(String buttonOrder) {
		this.buttonOrder = buttonOrder;
	}

	public MedicalRegisterButtonPopInfo getButtonPopInfoModel() {
		return this.buttonPopInfoModel;
	}
	public void setButtonPopInfoModel(MedicalRegisterButtonPopInfo buttonPopInfoModel) {
		this.buttonPopInfoModel = buttonPopInfoModel;
	}

	public MedicalRegisterButtonPopInfo getButtonPopUp() {
		return this.buttonPopUp;
	}
	public void setButtonPopUp(MedicalRegisterButtonPopInfo buttonPopUp) {
		this.buttonPopUp = buttonPopUp;
	}

	public String getButtonStyle() {
		return this.buttonStyle;
	}
	public void setButtonStyle(String buttonStyle) {
		this.buttonStyle = buttonStyle;
	}

	public String getButtonText() {
		return this.buttonText;
	}
	public void setButtonText(String buttonText) {
		this.buttonText = buttonText;
	}

	public String getButtonTips() {
		return this.buttonTips;
	}
	public void setButtonTips(String buttonTips) {
		this.buttonTips = buttonTips;
	}

	public String getButtonUrl() {
		return this.buttonUrl;
	}
	public void setButtonUrl(String buttonUrl) {
		this.buttonUrl = buttonUrl;
	}

	public String getButtonUrlJson() {
		return this.buttonUrlJson;
	}
	public void setButtonUrlJson(String buttonUrlJson) {
		this.buttonUrlJson = buttonUrlJson;
	}

}
