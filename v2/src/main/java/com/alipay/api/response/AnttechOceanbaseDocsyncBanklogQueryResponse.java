package com.alipay.api.response;

import java.util.List;
import com.alipay.api.internal.mapping.ApiField;
import com.alipay.api.internal.mapping.ApiListField;
import com.alipay.api.domain.BankLogOpenApiDTO;

import com.alipay.api.AlipayResponse;

/**
 * ALIPAY API: anttech.oceanbase.docsync.banklog.query response.
 * 
 * @author auto create
 * @since 1.0, 2026-11-03 21:42:59
 */
public class AnttechOceanbaseDocsyncBanklogQueryResponse extends AlipayResponse {

	private static final long serialVersionUID = 8263958383439696581L;

	/** 
	 * null
	 */
	@ApiListField("bank_log_dto_list")
	@ApiField("bank_log_open_api_d_t_o")
	private List<BankLogOpenApiDTO> bankLogDtoList;

	/** 
	 * 总条数
	 */
	@ApiField("total_items")
	private Long totalItems;

	public void setBankLogDtoList(List<BankLogOpenApiDTO> bankLogDtoList) {
		this.bankLogDtoList = bankLogDtoList;
	}
	public List<BankLogOpenApiDTO> getBankLogDtoList( ) {
		return this.bankLogDtoList;
	}

	public void setTotalItems(Long totalItems) {
		this.totalItems = totalItems;
	}
	public Long getTotalItems( ) {
		return this.totalItems;
	}

}
