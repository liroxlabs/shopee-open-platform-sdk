# v2.payment.get_wallet_transaction_list

method: GET  path: /api/v2/payment/get_wallet_transaction_list

## Request Parameters

- page_no (int) REQUIRED
  desc: Specifies the starting entry of data to return in the current call. Default is 0. if data is more than one page, the offset can be some entry to start
- page_size (int) REQUIRED
  desc: If many transactions are available to retrieve, you may need to call GetTransactionList multiple times to retrieve all the data. Each result set is re
- create_time_from (int) REQUIRED
  desc: The create_time_from field is the starting date range. The maximum date range that may be specified with the create_time_from and create_time_to field
- create_time_to (int) REQUIRED
  desc: The create_time_to field is the ending date range. The maximum date range that may be specified with the create_time_from and create_time_to fields is
- wallet_type (string) REQUIRED
  desc: This field indicates the wallet type.
- transaction_type (string) REQUIRED
  desc: <p>Transaction type APIs:&nbsp;<br /></p><p>ESCROW_VERIFIED_ADD = 101;&nbsp; // Escrow has been verified and paid to seller&nbsp;&nbsp;&nbsp;&nbsp;&nb
- money_flow (string) REQUIRED
  desc: <p>It's to indicate whether user wants to only return :&nbsp;</p><p>MONEY_IN = addition&nbsp;<br />MONEY_OUT = Deduction</p><p><br /></p><p>if not spe
- transaction_tab_type (string) REQUIRED
  desc: <p><b>NOTE: Only 1 'transaction tab type' value should be passed in.</b></p><p>Passing in more than 1 value (eg: comma separated values) will return d

## Response Parameters

response (object): 
  transaction_list (object[]): 
    status (string): The status of the transaction，available values: FAILED,COMPLETED,PENDING,INITIAL.
    transaction_type (string): The type of transaction.
    txn_title (string): <p>The transaction title sent by client (Adjustment Center) for adjustments, Only for ID local sellers for now.</p>
    amount (float): The amount of transaction.
    current_balance (float): The current balance of this account.
    create_time (int): The create time of the transaction.
    order_sn (string): Shopee's unique identifier for an order.
    refund_sn (string): The serial number of return.
    withdrawal_type (string): The type of withdrawal.
    transaction_fee (float): This field indicates the transaction fee.
    description (string): The detailed description of TOPUP SUCCESS and TOPUP FAILED.
    buyer_name (string): The name of buyer.
    pay_order_list (object[]): 
      order_sn (string): Shopee's unique identifier for an order.
      shop_name (string): Name of the shop.
    shop_name (string): Name of the shop.
    withdrawal_id (int): <p>Withdrawal ID when transaction type is withdraw_created, withdrawal_completed, withdrawal_cancelled.</p>
    reason (string): The reason for ADJUSTMENT_ADD and ADJUSTMENT_MINUS.
    root_withdrawal_id (int): Use this field to indicate the event where a withdrawal is split into several withdrawals due to the withdrawal limit.
    transaction_tab_type (string): <p><b>Description:</b></p><p>A new response parameter added after:&nbsp;https://confluence.shopee.io/display/SPCT/%5BPRD
    money_flow (string): <p>New response parameter provided after:&nbsp;https://confluence.shopee.io/display/SPCT/%5BPRD%5D+%5BOpen+API%5D+Update
    outlet_shop_name (string): <p>The outlet shop name where this outlet transaction came from.&nbsp;(In the Original Instant Mart concept, outlet tran
  more (boolean): 
request_id (string): 
message (string): 
error (string): 

## Response Sample

```json
(none)
```
