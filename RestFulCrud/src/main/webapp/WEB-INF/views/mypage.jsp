<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="fn" uri="jakarta.tags.functions"%>

<%@ include file="./include/header.jsp"%>

<script type="text/javascript" src="/js/jquery-3.6.0.js"></script>
<script type="text/javascript" src="/js/axios.min.js"></script>


<script>
function handleImgFileSelect(e) {
  const files = e.target.files;
  const filesArr = Array.from(files);

  filesArr.forEach(function(f) {
    const reader = new FileReader();

    reader.onload = function(e) {
      document.getElementById("profileImage").src = e.target.result;
    }

    reader.readAsDataURL(f);

    //비동기 파일업로드
    let formData = new FormData();

    for(let i=0; i<files.length; i++){
    
      formData.append("uploadFile",files[i]);
    }

    for(const [key,value] of formData.entries()){
      console.log(key, ":", value);
    }

    //axios
    axios.post("/mypage/profile",formData,{
      headers :{
        "Content-type": "multipart/form=data"
      }
      
    })
    .then((response =>{
      console.log("응답결과 :" ,response.data);

    }))
    .catch(function(){
      console.error("오류 :", error)
    })

  });
}

document.addEventListener("DOMContentLoaded", function() {
  const profileImage = document.getElementById("profileImage");
  const uploadFile = document.getElementById("uploadFile");

  if(profileImage) {
    profileImage.addEventListener("click", function() {
      uploadFile.click();
    });
  }

  if(uploadFile) {
    uploadFile.addEventListener("change", handleImgFileSelect);
  }
});
</script>
<p>${usersVO}</p>
<section class="d-flex vh-100">

	<div
		class="container-fluid row justify-content-center align-content-center">

		<div class="card" style="width: 80%;">
			<div class="card-header p-2">
				<div class="text-center">
					<p>${usersVO.fileGroupVO.fileDetailVOList[0].fileSaveLocate}</p>
					<img class="profile-user-img img-fluid img-circle"
						src="/upload${usersVO.fileGroupVO.fileDetailVOList[0].fileSaveLocate}"
						alt="User profile picture" id="profileImage"
						style="cursor: pointer;" /> <input type="file" id="uploadFile"
						style="display: none;" />
				</div>
				<h3 class="profile-username text-center">${usersVO.email}</h3>
				<p class="text-muted text-center">${usersVO.email}</p>
			</div>

			<div class="card-body">
				<div class="tab-content">
					<div class="tab-pane active" id="settings">
						<form class="form-horizontal">
							<div class="form-group row">
								<label class="col-sm-2 col-form-label">Email</label>
								<div class="col-sm-10">
									<input type="email" class="form-control"
										value="${usersVO.email}" placeholder="이메일">
								</div>
							</div>
							<div class="form-group row">
								<label class="col-sm-2 col-form-label">Password</label>
								<div class="col-sm-10">
									<input type="text" class="form-control"
										value="${usersVO.password}" placeholder="비밀번호">
								</div>
							</div>
							<div class="form-group row">
								<label class="col-sm-2 col-form-label">CreatedAt</label>
								<div class="col-sm-10">
									<fmt:formatDate value="${usersVO.createdAt}"
										pattern="yyyy-MM-dd" var="createdAtNew" />
									<input type="date" class="form-control" value="${createdAtNew}"
										placeholder="CreatedAt">
								</div>
							</div>
							<div class="form-group row">
								<label class="col-sm-2 col-form-label">UpdatedAt</label>
								<div class="col-sm-10">
									<fmt:formatDate value="${usersVO.updatedAt}"
										pattern="yyyy-MM-dd" var="updatedAtNew" />
									<input type="date" class="form-control" value="${updatedAtNew}"
										placeholder="UpdatedAt">
								</div>
							</div>
							<div class="form-group row">
								<div class="offset-sm-2 col-sm-10">
									<div class="checkbox">
										<label> <c:if test="${usersVO.enabled == '1'}">
												<c:set var="chk" value="checked" />
											</c:if> <input type="checkbox" ${chk} /> 활성화
										</label>
									</div>
								</div>
							</div>
							<div class="form-group row">
								<div class="offset-sm-2 col-sm-10">
									<button type="submit" class="btn btn-danger">Submit</button>
								</div>
							</div>
						</form>
					</div>
				</div>
			</div>
		</div>

	</div>
</section>

<%@ include file="./include/footer.jsp"%>