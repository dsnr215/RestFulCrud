<%@page import="java.net.URLDecoder"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!-- 헤더 시작 -->
<%@ include file="../include/header.jsp"%> <!-- 정적  -->

<%//스크립틀릿
   String Shipping_name = "";
   String Shipping_zipCode = "";
   String Shipping_country = "";
   String Shipping_addressName = "";
   String Shipping_addressDetName = "";
   String Shipping_shippingDate = "";
   String Shipping_cartId = "";

   Cookie[] cookies = request.getCookies();
   //쿠키의 개수만큼 반복
   for(int i=0;i<cookies.length;i++){
      Cookie thisCookie = cookies[i];
      //쿠키 이름 가져옴
//       out.print(thisCookie.getName() + "<br />");
      //쿠키 값 가져옴
//       out.print(URLDecoder.decode(thisCookie.getValue(),"UTF-8")+"<br />");
      if(thisCookie.getName().equals("Shipping_name")){
         Shipping_name = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
      if(thisCookie.getName().equals("Shipping_zipCode")){
         Shipping_zipCode = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
      if(thisCookie.getName().equals("Shipping_country")){
         Shipping_country = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
      if(thisCookie.getName().equals("Shipping_addressName")){
         Shipping_addressName = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
      if(thisCookie.getName().equals("Shipping_shippingDate")){
         Shipping_shippingDate = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
      if(thisCookie.getName().equals("Shipping_cartId")){
         Shipping_cartId = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
      if(thisCookie.getName().equals("Shipping_addressDetName")){
          Shipping_addressDetName = URLDecoder.decode(thisCookie.getValue(),"UTF-8");
      }
   }
%>

<div class="row" style="width:100%;">
   <!-- col-md-12 : width:100%; -->
   <div class="col-md-12">
      <div class="row" align="center">
       <!-- --------------------주문 정보 시작-------------------- -->
         <div class="container col-8 alert alert-info">
         
            <div class="text-center">
               <h1>영수증</h1>
            </div>
            
            <!-- 고객 정보 시작 : cookie사용-->
            <div class="row justify-content-between">
               <strong>배송 주소</strong><br />
               성명 : <%=Shipping_name %> <br />
               우편번호 : <%=Shipping_zipCode %> <br />
               주소 : <%=Shipping_addressName%> &nbsp; <%=Shipping_addressDetName%>
            </div>
            
            <div class="col-4" align="right">
               <p>
                  <em>배송일 : <%=Shipping_shippingDate%></em>
               </p>
            </div>
            
            <!-- 상품 정보 시작 : session 사용 -->
            <div>
               <table class="table table-hover">
                  <tr>
                     <th class="text-center">상품명</th>
                     <th class="text-center">#</th>
                     <th class="text-center">가격</th>
                     <th class="text-center">소계</th>
                  </tr>
                  
                  <!-- 총액 변수 -->
                  <c:set var="totalPrice" value="0" />
                  
                  <c:forEach var="productVO" items="${cartList}" varStatus="stat">
	                  <tr>
	                     <td class="text-center"><em>${productVO.pname}</em></td>
	                     <td class="text-center">${productVO.quantity}</td>
	                     <td class="text-center">${productVO.unitPrice}원</td>
	                     <td class="text-center">${productVO.unitPrice * productVO.quantity}원</td>
	                  </tr>
	                  
	                  <!-- 값 누적 -->
					  <c:set var="totalPrice" value="${totalPrice + (productVO.unitPrice * productVO.quantity)}" />
                  </c:forEach>
                  
                  <tr>
                     <td></td>
                     <td></td>
                     <td class="text-right"><strong>총액:</strong></td>
                     <td class="text-center text-danger"><strong>${totalPrice}원</strong></td>
                  </tr>
               </table>
               
               <a href="/product/shippingInfo?cartId=${cartId}"
               class="btn btn-secondary" role="button">이전</a>
               <a href="/product/thankCustomer" class="btn btn-success"
               role="button">주문 완료</a>
               <a href="/product/checkOutCancelled" class="btn btn-secondary"
               role="button">취소</a>
            </div>
            <!-- 상품 정보 끝 -->
         </div>
         <!-- --------------------주문 정보 끝-------------------- -->   
      </div>
   </div>
</div>


<%@ include file="../include/footer.jsp"%>
<!-- 풋터 끝 -->
