package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.ValidateProductInfo;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: grandsecurity.bizrisks.cacertapply.verifyresult.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-17 10:08:02
 */
public class GrandsecurityBizrisksCacertapplyVerifyresultQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 6164243836115459333L;

	/** 
	 * 失败码
	 */
	@ApiField("error_code")
	private String errorCode;

	/** 
	 * 失败了
	 */
	@ApiField("error_msg")
	private String errorMsg;

	/** 
	 * 查询成功与否
	 */
	@ApiField("query_success")
	private Boolean querySuccess;

	/** 
	 * 每个成功产品返回一个对象，非该产品适用的字段不返回；successfulProducts仅包含已成功的产品；整体未成功时，仍可返回已成功的部分产品；整体成功的判定规则（全部产品成功或任一产品成功）需在接入前约定；核身处理中、核身失败及核身过期需要通过不同的failCode区分，不能仅凭success=false判断最终失败；查询异常（例如无权访问、verifyId不存在）应与核身结果区分，具体 HTTP 状态码及异常响应结构另行约定。
	 */
	@ApiListField("successful_products")
	@ApiField("validate_product_info")
	private List<ValidateProductInfo> successfulProducts;

	public void setErrorCode(String errorCode) {
		this.errorCode = errorCode;
	}
	public String getErrorCode( ) {
		return this.errorCode;
	}

	public void setErrorMsg(String errorMsg) {
		this.errorMsg = errorMsg;
	}
	public String getErrorMsg( ) {
		return this.errorMsg;
	}

	public void setQuerySuccess(Boolean querySuccess) {
		this.querySuccess = querySuccess;
	}
	public Boolean getQuerySuccess( ) {
		return this.querySuccess;
	}

	public void setSuccessfulProducts(List<ValidateProductInfo> successfulProducts) {
		this.successfulProducts = successfulProducts;
	}
	public List<ValidateProductInfo> getSuccessfulProducts( ) {
		return this.successfulProducts;
	}

}
