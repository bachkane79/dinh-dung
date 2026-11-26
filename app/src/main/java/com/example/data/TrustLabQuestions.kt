package com.example.data

import com.example.model.QuizQuestion

internal val trustLabQuestions = listOf(
    QuizQuestion(
        id = 1,
        title = "Học bổng qua SMS",
        situationText = "Một tin nhắn báo bạn nhận học bổng dù bạn chưa nộp hồ sơ. Link rút gọn yêu cầu nhập mã OTP trong 30 phút. Bước tiếp theo phù hợp nhất là gì?",
        options = listOf(
            "Mở link để xem đơn vị cấp học bổng, rồi mới quyết định",
            "Tìm thông báo trên website chính thức của trường hoặc hỏi giáo viên",
            "Trả lời tin nhắn để yêu cầu họ gửi ảnh giấy chứng nhận"
        ),
        correctIndex = 1,
        explanation = "Mã OTP có thể xác nhận đăng nhập hoặc giao dịch. Không nhập mã theo yêu cầu trong tin nhắn. Hãy tự tìm kênh chính thức của trường để kiểm tra."
    ),
    QuizQuestion(
        id = 2,
        title = "Cuộc gọi video xin tiền",
        situationText = "Một người quen gọi video từ tài khoản thường dùng và nhờ chuyển tiền gấp. Hình ảnh hơi giật. Bạn làm gì trước?",
        options = listOf(
            "Gọi lại qua số điện thoại của người đó mà bạn đã lưu từ trước",
            "Nhờ họ gọi video lại bằng chính tài khoản đó",
            "Chuyển một phần nhỏ rồi chờ họ xác nhận"
        ),
        correctIndex = 0,
        explanation = "Hình giật có thể do mạng yếu, còn tài khoản thật có thể đã bị chiếm. Xác nhận qua số đã lưu hoặc một kênh độc lập trước khi chuyển tiền."
    ),
    QuizQuestion(
        id = 3,
        title = "Ứng dụng xin quyền trợ năng",
        situationText = "Một app chỉnh ảnh tải từ link trong bình luận yêu cầu đọc SMS và bật trợ năng để mở bộ lọc. Bạn nên xử lý thế nào?",
        options = listOf(
            "Bật trợ năng nhưng từ chối đọc SMS",
            "Cấp quyền rồi tắt mạng trong khi chỉnh ảnh",
            "Từ chối quyền, gỡ app và tìm ứng dụng từ nguồn chính thức"
        ),
        correctIndex = 2,
        explanation = "Các quyền này không phù hợp với bộ lọc ảnh. Nếu đã cấp, hãy thu hồi quyền trong Cài đặt rồi gỡ app. Yêu cầu quyền lạ là dấu hiệu để kiểm tra, chưa đủ để kết luận app là mã độc."
    ),
    QuizQuestion(
        id = 4,
        title = "Mã QR nhận quà",
        situationText = "Một poster ở cổng trường có mã QR nhận quà. Trang mở ra yêu cầu đăng nhập bằng tài khoản trường. Bạn nên làm gì?",
        options = listOf(
            "Hỏi ban tổ chức qua kênh của trường trước khi nhập thông tin",
            "Nhập mật khẩu nếu trang có biểu tượng ổ khóa",
            "Dùng chế độ ẩn danh rồi đăng nhập"
        ),
        correctIndex = 0,
        explanation = "Mã QR có thể bị dán đè. Ổ khóa chỉ cho biết kết nối được mã hóa, còn chế độ ẩn danh không bảo vệ mật khẩu bạn nhập vào trang giả."
    ),
    QuizQuestion(
        id = 5,
        title = "Bị chế ảnh trong nhóm lớp",
        situationText = "Một bạn đăng ảnh chế về bạn trong nhóm lớp và nhiều người chia sẻ lại. Bạn muốn dừng việc này mà không làm ảnh lan rộng. Bạn làm gì?",
        options = listOf(
            "Đăng lại ảnh ở nhóm khác để nhờ mọi người bênh vực",
            "Lưu bằng chứng riêng tư, báo cáo bài đăng và nhờ người lớn tin cậy hỗ trợ",
            "Xóa toàn bộ tin nhắn rồi rời nhóm ngay"
        ),
        correctIndex = 1,
        explanation = "Giữ bằng chứng ở nơi riêng tư để người hỗ trợ hiểu tình huống. Báo cáo nội dung và nhờ giáo viên hoặc người lớn tin cậy giúp, tránh đăng lại ảnh."
    ),
    QuizQuestion(
        id = 6,
        title = "Mật khẩu dùng lại",
        situationText = "Một diễn đàn thông báo bị lộ dữ liệu. Bạn từng dùng cùng mật khẩu ở đó và ở email. Việc nào cần làm trước?",
        options = listOf(
            "Đổi mật khẩu diễn đàn, đợi email cảnh báo rồi mới xử lý",
            "Thêm một ký tự vào cuối cùng mật khẩu trên mọi tài khoản",
            "Đổi mật khẩu email và các tài khoản dùng lại mật khẩu, bật xác thực hai bước"
        ),
        correctIndex = 2,
        explanation = "Email thường dùng để đặt lại mật khẩu cho các dịch vụ khác. Hãy ưu tiên bảo vệ email, dùng mật khẩu riêng cho mỗi tài khoản và kiểm tra các phiên đăng nhập lạ."
    ),
    QuizQuestion(
        id = 7,
        title = "Ảnh riêng tư bị đe dọa phát tán",
        situationText = "Một tài khoản lạ dọa đăng ảnh riêng của bạn nếu bạn không chuyển tiền. Lựa chọn nào giúp bạn được hỗ trợ an toàn hơn?",
        options = listOf(
            "Giữ bằng chứng về lời đe dọa, báo cáo và nhờ người lớn tin cậy hỗ trợ ngay",
            "Chuyển một khoản nhỏ để họ xóa ảnh trước",
            "Gửi ảnh đó cho cả nhóm bạn để hỏi ý kiến"
        ),
        correctIndex = 0,
        explanation = "Chuyển tiền không bảo đảm họ sẽ dừng. Giữ bằng chứng về tài khoản và lời đe dọa ở nơi riêng tư, tránh gửi thêm ảnh hoặc thông tin cá nhân và tìm người hỗ trợ."
    ),
    QuizQuestion(
        id = 8,
        title = "Link giao hàng thu thêm phí",
        situationText = "Bạn đang chờ một đơn hàng. Một tin nhắn yêu cầu trả phí giao lại qua link lạ và nhập thông tin thẻ. Bạn xác minh bằng cách nào?",
        options = listOf(
            "Nhập thẻ vì khoản phí nhỏ và đúng lúc đang chờ hàng",
            "Mở app mua hàng hoặc website hãng vận chuyển mà bạn tự tìm để tra đơn",
            "Gọi vào số hỗ trợ hiển thị trên trang thanh toán trong tin nhắn"
        ),
        correctIndex = 1,
        explanation = "Kẻ gian có thể gửi tin trùng lúc bạn đang chờ hàng. Tra bằng mã đơn qua kênh chính thức và chỉ thanh toán khi thấy yêu cầu hợp lệ ở đó."
    ),
    QuizQuestion(
        id = 9,
        title = "Đăng ảnh có lộ thông tin",
        situationText = "Bạn muốn đăng ảnh thẻ dự thi để khoe đã hoàn thành kỳ thi. Trong ảnh có mã QR, số báo danh và ngày sinh. Làm gì hợp lý nhất?",
        options = listOf(
            "Chỉ che tên vì người lạ không biết đó là ai",
            "Đăng lên story vì sau 24 giờ ảnh tự biến mất",
            "Chụp lại góc khác hoặc che toàn bộ thông tin nhận dạng trước khi đăng"
        ),
        correctIndex = 2,
        explanation = "Mã QR có thể chứa thông tin khó thấy bằng mắt. Story vẫn có thể bị chụp lại. Tốt nhất dùng ảnh khác hoặc che cả mã và thông tin nhận dạng."
    ),
    QuizQuestion(
        id = 10,
        title = "Đã nhập mật khẩu vào trang giả",
        situationText = "Bạn vừa nhập mật khẩu email vào trang giả và nhận ra ngay sau đó. Việc nào giúp hạn chế thiệt hại?",
        options = listOf(
            "Mở trang chính thức để đổi mật khẩu, đăng xuất các phiên lạ và bật xác thực hai bước",
            "Đóng tab, xóa lịch sử rồi chờ xem có cảnh báo không",
            "Gửi email cho trang giả đề nghị họ xóa mật khẩu"
        ),
        correctIndex = 0,
        explanation = "Đóng tab không lấy lại được mật khẩu đã gửi. Dùng thiết bị đáng tin cậy để đổi mật khẩu, kiểm tra phương thức khôi phục và thoát các phiên lạ. Đổi cả ở nơi từng dùng lại mật khẩu."
    ),
    QuizQuestion(
        id = 11,
        title = "Bài đăng gây sốc chưa rõ nguồn",
        situationText = "Một video ngắn tố một học sinh gian lận. Bản gốc không rõ nguồn, nhưng bạn bè đang rủ chia sẻ. Bạn nên làm gì?",
        options = listOf(
            "Chia sẻ kèm chữ chưa xác minh để mọi người tự đánh giá",
            "Tạm dừng chia sẻ và kiểm tra nguồn gốc, bối cảnh hoặc thông báo của trường",
            "Chỉ chia sẻ vào nhóm kín vì người ngoài không xem được"
        ),
        correctIndex = 1,
        explanation = "Video có thể bị cắt mất bối cảnh hoặc gán sai người. Chưa có nguồn đáng tin thì tránh phát tán, vì kể cả nhóm kín cũng có thể chuyển tiếp."
    ),
    QuizQuestion(
        id = 12,
        title = "Chia sẻ vị trí khi đi chơi",
        situationText = "Một ứng dụng công khai vị trí theo thời gian thực trên hồ sơ. Bạn chỉ muốn một người thân biết mình đang đi đâu tối nay. Bạn chọn gì?",
        options = listOf(
            "Bật công khai vị trí rồi tắt khi về nhà",
            "Đăng vị trí lên story dành cho toàn bộ danh sách bạn bè",
            "Chia sẻ riêng với người thân trong thời gian cần thiết rồi kiểm tra đã tắt"
        ),
        correctIndex = 2,
        explanation = "Chỉ chia sẻ cho người cần biết và đặt thời hạn phù hợp. Vị trí theo thời gian thực có thể tiết lộ cả lộ trình và nơi bạn thường lui tới."
    ),
    QuizQuestion(
        id = 13,
        title = "Bình chọn cho lớp",
        situationText = "Bạn cùng lớp gửi link bình chọn văn nghệ. Trang yêu cầu đăng nhập Facebook để ghi nhận phiếu, nhưng địa chỉ không thuộc Facebook. Bạn làm gì?",
        options = listOf(
            "Đăng nhập nếu trang có ảnh logo của cuộc thi",
            "Hỏi bạn qua kênh khác và kiểm tra cuộc thi từ thông báo của trường",
            "Nhờ bạn gửi lại đường link rồi đăng nhập"
        ),
        correctIndex = 1,
        explanation = "Tài khoản của bạn cùng lớp có thể bị chiếm. Kiểm tra cuộc thi qua thông báo chính thức và tránh nhập mật khẩu vào trang đó."
    ),
    QuizQuestion(
        id = 14,
        title = "Vé xem nhạc bán lại",
        situationText = "Người bán vé gửi ảnh vé có mã QR và đòi chuyển cọc trước khi cho bạn xem trên nền tảng bán vé. Bạn chọn cách nào?",
        options = listOf(
            "Dùng tính năng chuyển nhượng hoặc mua lại chính thức nếu có",
            "Chuyển cọc vì ảnh vé có đủ tên và số ghế",
            "Yêu cầu thêm ảnh căn cước rồi chuyển cọc"
        ),
        correctIndex = 0,
        explanation = "Ảnh vé và giấy tờ đều có thể bị sao chép. Kênh chuyển nhượng chính thức cho bạn kiểm tra vé và điều kiện giao dịch."
    ),
    QuizQuestion(
        id = 15,
        title = "Cửa hàng giá rẻ bất thường",
        situationText = "Một cửa hàng mới bán tai nghe bằng nửa giá thị trường và yêu cầu thanh toán ngoài sàn. Bạn xử lý thế nào?",
        options = listOf(
            "Kiểm tra lịch sử cửa hàng và giữ thanh toán trong sàn có bảo vệ người mua",
            "Chuyển khoản riêng nếu người bán gửi ảnh đơn hàng đã đóng gói",
            "Đặt một món rẻ ngoài sàn để thử độ uy tín"
        ),
        correctIndex = 0,
        explanation = "Giao dịch trong sàn thường giữ được thông tin đơn và cơ chế khiếu nại. Ảnh đóng gói không bảo đảm bạn sẽ nhận đúng hàng."
    ),
    QuizQuestion(
        id = 16,
        title = "Phí để nhận việc",
        situationText = "Một nơi tuyển việc làm online yêu cầu đóng tiền mở tài khoản trước khi giao việc. Bạn nên làm gì?",
        options = listOf(
            "Dừng thanh toán và tự xác minh doanh nghiệp cùng điều kiện tuyển dụng",
            "Đóng khoản nhỏ nhất để xem có nhận được việc không",
            "Xin họ ghi cam kết hoàn phí rồi chuyển khoản"
        ),
        correctIndex = 0,
        explanation = "Cam kết qua tin nhắn không bảo đảm hoàn tiền. Hãy kiểm tra nhà tuyển dụng qua thông tin độc lập trước khi gửi tiền hoặc giấy tờ."
    ),
    QuizQuestion(
        id = 17,
        title = "Giả danh bộ phận kỹ thuật",
        situationText = "Người tự xưng là kỹ thuật viên của trường đề nghị bạn cài app điều khiển từ xa để sửa lỗi tài khoản. Bạn làm gì trước?",
        options = listOf(
            "Liên hệ bộ phận kỹ thuật qua số hoặc cổng hỗ trợ của trường",
            "Cài app rồi ngồi nhìn màn hình trong lúc họ thao tác",
            "Chỉ cho điều khiển vài phút vì lỗi đang gấp"
        ),
        correctIndex = 0,
        explanation = "Công cụ điều khiển từ xa có thể cho người khác xem dữ liệu và thao tác trên máy. Hãy xác minh yêu cầu qua kênh hỗ trợ của trường trước."
    ),
    QuizQuestion(
        id = 18,
        title = "Nhận nhầm tiền chuyển khoản",
        situationText = "Người lạ nói họ chuyển nhầm vào tài khoản bạn và yêu cầu gửi trả sang một tài khoản khác. Bạn làm gì?",
        options = listOf(
            "Chuyển ngay sang tài khoản họ chỉ để tránh rắc rối",
            "Không sử dụng khoản tiền và liên hệ ngân hàng qua kênh chính thức",
            "Tự gửi ngược về số tài khoản họ nhắn là tài khoản gốc"
        ),
        correctIndex = 1,
        explanation = "Hãy xác nhận giao dịch trong app ngân hàng và đề nghị ngân hàng hướng dẫn cách hoàn trả. Đừng tự chuyển sang tài khoản do người gọi chỉ định."
    ),
    QuizQuestion(
        id = 19,
        title = "Ảnh chụp biên lai",
        situationText = "Bạn bán sách cũ. Người mua gửi ảnh báo chuyển khoản thành công, nhưng app ngân hàng của bạn chưa ghi nhận tiền. Bạn làm gì?",
        options = listOf(
            "Giao sách nếu biên lai có mã giao dịch",
            "Giao sách nếu người mua gửi thêm video mở biên lai",
            "Chờ xác nhận giao dịch trong tài khoản mình trước khi giao sách"
        ),
        correctIndex = 2,
        explanation = "Ảnh và video biên lai không xác nhận tiền đã vào tài khoản bạn. Kiểm tra số dư hoặc lịch sử giao dịch từ ngân hàng của mình."
    ),
    QuizQuestion(
        id = 20,
        title = "Hóa đơn đổi tài khoản",
        situationText = "Email của câu lạc bộ gửi thông báo đổi số tài khoản nhận phí ngay trước hạn đóng. Bạn xác minh thế nào?",
        options = listOf(
            "Trả lời đúng email đó hỏi có phải thông báo thật không",
            "Gọi người phụ trách qua số đã lưu để xác nhận thay đổi",
            "Chuyển số tiền nhỏ rồi gửi ảnh xác nhận vào email"
        ),
        correctIndex = 1,
        explanation = "Nếu hộp thư bị chiếm quyền, người gửi vẫn có thể trả lời từ đúng địa chỉ. Kiểm tra qua một kênh độc lập trước khi chuyển."
    ),
    QuizQuestion(
        id = 21,
        title = "Thông báo duyệt đăng nhập",
        situationText = "Điện thoại hiện yêu cầu phê duyệt đăng nhập dù bạn không mở dịch vụ đó. Bạn nên làm gì?",
        options = listOf(
            "Duyệt một lần để xem thiết bị nào đang đăng nhập",
            "Tắt thông báo để yêu cầu không hiện lên nữa",
            "Từ chối yêu cầu và kiểm tra bảo mật tài khoản qua ứng dụng chính thức"
        ),
        correctIndex = 2,
        explanation = "Việc duyệt có thể cấp quyền cho người khác. Sau khi từ chối, xem các phiên đang hoạt động và đổi mật khẩu nếu có dấu hiệu bị lộ."
    ),
    QuizQuestion(
        id = 22,
        title = "Mã khôi phục tài khoản",
        situationText = "Sau khi bật xác thực hai bước, dịch vụ cấp mã dự phòng. Bạn lưu chúng ở đâu?",
        options = listOf(
            "Nơi riêng tư được bảo vệ và có thể truy cập khi mất điện thoại",
            "Tin nhắn nhóm gia đình để nhiều người giữ hộ",
            "Ghi chú chia sẻ có link công khai để mở từ mọi thiết bị"
        ),
        correctIndex = 0,
        explanation = "Mã dự phòng có thể thay bước xác thực thứ hai. Giữ mã ở nơi riêng tư, chẳng hạn một két lưu trữ bảo mật mà bạn vẫn truy cập được khi mất máy."
    ),
    QuizQuestion(
        id = 23,
        title = "Máy tính công cộng",
        situationText = "Bạn phải mở email trên máy tính dùng chung ở thư viện. Việc nào nên làm khi xong?",
        options = listOf(
            "Chỉ đóng tab vì người tiếp theo sẽ mở tab mới",
            "Đăng xuất, từ chối lưu mật khẩu và dọn tệp cá nhân đã tải về",
            "Xóa lịch sử duyệt web rồi rời máy khi tài khoản vẫn đang mở"
        ),
        correctIndex = 1,
        explanation = "Đóng tab hoặc xóa lịch sử có thể để lại phiên đăng nhập và tệp tải xuống. Nếu máy có dấu hiệu bất thường, dùng thiết bị tin cậy để kiểm tra phiên."
    ),
    QuizQuestion(
        id = 24,
        title = "Mất điện thoại",
        situationText = "Bạn mất điện thoại có SIM đang hoạt động và đã đăng nhập nhiều tài khoản. Bạn nên làm gì sớm?",
        options = listOf(
            "Chờ điện thoại hiện vị trí vào ngày hôm sau rồi mới xử lý",
            "Dùng công cụ tìm để khóa máy và liên hệ nhà mạng khóa SIM",
            "Xóa số điện thoại khỏi danh bạ của người thân"
        ),
        correctIndex = 1,
        explanation = "Khóa máy từ xa nếu đã bật tính năng, chặn SIM và kiểm tra phiên đăng nhập giúp giảm nguy cơ người nhặt máy truy cập tài khoản."
    ),
    QuizQuestion(
        id = 25,
        title = "Trình quản lý mật khẩu",
        situationText = "Bạn muốn mỗi tài khoản có mật khẩu riêng nhưng khó nhớ hết. Cách nào phù hợp hơn?",
        options = listOf(
            "Dùng một mật khẩu gốc và đổi vài ký tự theo tên website",
            "Lưu tất cả vào tệp văn bản không khóa trên máy dùng chung",
            "Dùng trình quản lý mật khẩu đáng tin cậy với mật khẩu chính mạnh"
        ),
        correctIndex = 2,
        explanation = "Trình quản lý có thể tạo và lưu mật khẩu riêng. Bảo vệ kho bằng mật khẩu chính mạnh và thiết lập phương án khôi phục an toàn."
    ),
    QuizQuestion(
        id = 26,
        title = "Cấp quyền cho ứng dụng bên thứ ba",
        situationText = "Công cụ tạo thời khóa biểu xin quyền đọc và gửi toàn bộ email. Bạn chỉ cần nó giúp sắp xếp lịch. Bạn làm gì?",
        options = listOf(
            "Cấp quyền vì trang đăng nhập chính thức của nhà cung cấp hiện lên",
            "Từ chối quyền email và chọn cách nhập lịch ít quyền hơn",
            "Chấp nhận vì có thể gỡ công cụ khỏi màn hình chính sau đó"
        ),
        correctIndex = 1,
        explanation = "Màn hình cấp quyền có thể là thật nhưng quyền được yêu cầu vẫn quá rộng. Nếu đã cấp, hãy thu hồi quyền trong phần ứng dụng kết nối."
    ),
    QuizQuestion(
        id = 27,
        title = "Thư mời đặt lại mật khẩu",
        situationText = "Email báo có yêu cầu đặt lại mật khẩu mà bạn không thực hiện. Bạn kiểm tra bằng cách nào?",
        options = listOf(
            "Mở trang tài khoản từ địa chỉ quen thuộc và xem hoạt động bảo mật",
            "Bấm nút hủy yêu cầu trong email trước khi nó hết hạn",
            "Chuyển tiếp email nguyên vẹn cho người lạ nhờ kiểm tra"
        ),
        correctIndex = 0,
        explanation = "Nút hủy cũng có thể dẫn sang trang giả, còn email có thể chứa link riêng. Hãy tự mở dịch vụ và kiểm tra các sự kiện đăng nhập."
    ),
    QuizQuestion(
        id = 28,
        title = "Đổi điện thoại trước khi bán",
        situationText = "Bạn sắp bán điện thoại cá nhân đã dùng lâu năm. Việc nào cần làm trước khi giao máy?",
        options = listOf(
            "Xóa ảnh trong thư viện rồi giao máy",
            "Sao lưu dữ liệu, gỡ tài khoản, tháo SIM và đặt lại cài đặt gốc",
            "Đổi mã khóa màn hình và gửi mã mới cho người mua"
        ),
        correctIndex = 1,
        explanation = "Xóa vài ứng dụng hoặc ảnh vẫn để lại dữ liệu. Sao lưu trước và xác nhận máy đã về màn hình thiết lập sau khi đặt lại."
    ),
    QuizQuestion(
        id = 29,
        title = "Màn hình khóa hiện mã",
        situationText = "Mã đăng nhập thường hiện nguyên văn trong thông báo khi màn hình đang khóa. Bạn muốn giảm nguy cơ người khác nhìn thấy. Làm gì?",
        options = listOf(
            "Ẩn nội dung thông báo nhạy cảm trên màn hình khóa",
            "Bật chế độ im lặng cho tin nhắn",
            "Tăng thời gian chờ khóa màn hình để đọc mã dễ hơn"
        ),
        correctIndex = 0,
        explanation = "Chế độ im lặng chỉ tắt âm thanh. Ẩn phần xem trước giúp hạn chế lộ mã và nội dung riêng tư khi máy vẫn khóa."
    ),
    QuizQuestion(
        id = 30,
        title = "Tiện ích trình duyệt quá nhiều quyền",
        situationText = "Tiện ích đổi màu một website xin quyền đọc và thay đổi dữ liệu trên tất cả website. Bạn làm gì?",
        options = listOf(
            "Cho quyền vì tiện ích chỉ thay màu giao diện",
            "Chọn tiện ích có quyền giới hạn ở trang cần dùng hoặc bỏ cài",
            "Cài trước rồi tắt biểu tượng tiện ích trên thanh công cụ"
        ),
        correctIndex = 1,
        explanation = "Ẩn biểu tượng không thu hồi quyền. Kiểm tra phạm vi truy cập và chỉ cho tiện ích hoạt động trên website cần thiết."
    ),
    QuizQuestion(
        id = 31,
        title = "Bản cập nhật qua quảng cáo",
        situationText = "Một quảng cáo nói trình duyệt đã lỗi thời và yêu cầu tải tệp cập nhật. Bạn nên kiểm tra ở đâu?",
        options = listOf(
            "Trang tải tệp của quảng cáo nếu có nhiều lượt tải",
            "Một trang chia sẻ tệp khác có tên phiên bản giống thông báo",
            "Mục cập nhật trong trình duyệt hoặc cửa hàng ứng dụng chính thức"
        ),
        correctIndex = 2,
        explanation = "Nguồn chính thức giúp giảm nguy cơ chạy tệp giả. Đừng dùng quảng cáo bật lên làm điểm bắt đầu tải bản cập nhật."
    ),
    QuizQuestion(
        id = 32,
        title = "Wi-Fi ở quán cà phê",
        situationText = "Hai mạng Wi-Fi có tên gần giống nhau. Bạn cần gửi tài liệu có thông tin cá nhân. Cách nào phù hợp?",
        options = listOf(
            "Chọn mạng có tín hiệu mạnh hơn vì thường gần bộ phát chính",
            "Xác nhận mạng với nhân viên hoặc dùng dữ liệu di động khi gửi",
            "Kết nối mạng có tên quán và bỏ qua cảnh báo chứng chỉ nếu có"
        ),
        correctIndex = 1,
        explanation = "Tên mạng có thể bị bắt chước. Dùng mạng đã xác nhận hoặc dữ liệu di động và không bỏ qua cảnh báo chứng chỉ."
    ),
    QuizQuestion(
        id = 33,
        title = "Tệp bài tập có macro",
        situationText = "Bạn nhận tệp bài tập đuôi XLSM từ người chưa từng gửi tài liệu cho lớp. Tệp yêu cầu bật macro để xem đề. Bạn làm gì?",
        options = listOf(
            "Bật macro nếu tên tệp khớp tên môn học",
            "Xác minh với giáo viên qua kênh lớp và xin bản không cần macro",
            "Chuyển tiếp cho cả nhóm để xem ai mở được"
        ),
        correctIndex = 1,
        explanation = "Macro có thể chạy mã trên máy. Kiểm tra nguồn gửi và chỉ mở bản phù hợp với mục đích học tập."
    ),
    QuizQuestion(
        id = 34,
        title = "USB nhặt được",
        situationText = "Bạn nhặt được USB gần phòng thực hành, bên ngoài có ghi tên lớp. Bạn muốn tìm chủ. Làm gì?",
        options = listOf(
            "Cắm vào máy phòng thực hành để xem tên người trong tệp",
            "Cắm vào máy cá nhân rồi tắt Wi-Fi trong lúc đọc",
            "Giao USB cho giáo viên hoặc bộ phận phụ trách thiết bị"
        ),
        correctIndex = 2,
        explanation = "Thiết bị USB lạ có thể gây rủi ro khi cắm, kể cả khi máy không nối mạng. Giao cho người phụ trách theo quy trình của trường."
    ),
    QuizQuestion(
        id = 35,
        title = "Mất bản thảo trên máy",
        situationText = "Bạn muốn tránh mất bài dự thi nếu máy hỏng hoặc tệp bị ghi đè. Cách nào tốt hơn?",
        options = listOf(
            "Giữ bản sao ở nơi độc lập có lịch sử phiên bản và thử mở lại",
            "Tạo thêm một thư mục sao chép trên cùng ổ đĩa",
            "Chỉ đổi tên tệp gốc mỗi lần sửa bản thảo"
        ),
        correctIndex = 0,
        explanation = "Bản sao cùng ổ có thể mất theo máy. Lịch sử phiên bản và việc thử mở lại giúp bạn biết có thể phục hồi bài."
    ),
    QuizQuestion(
        id = 36,
        title = "Lịch học chia sẻ công khai",
        situationText = "Bạn tạo lịch nhóm có lịch học thêm và địa chỉ nhà các bạn. Bạn định chia sẻ đường link. Nên làm gì?",
        options = listOf(
            "Để ai có link cũng xem được vì link dài khó đoán",
            "Gửi link công khai rồi nhờ mọi người đừng chuyển tiếp",
            "Bỏ thông tin không cần thiết và mời đúng tài khoản thành viên"
        ),
        correctIndex = 2,
        explanation = "Link có thể bị chuyển tiếp. Giới hạn người xem và giảm dữ liệu trong lịch giúp bảo vệ cả nhóm."
    ),
    QuizQuestion(
        id = 37,
        title = "Ảnh chụp màn hình nói chuyện",
        situationText = "Bạn muốn đăng đoạn chat thú vị có tên, ảnh đại diện và lời nhắn của bạn mình. Bạn làm gì trước?",
        options = listOf(
            "Chỉ cắt phần giờ gửi rồi đăng",
            "Đổi đối tượng thành bạn bè và đăng ngay",
            "Hỏi người có liên quan và che chi tiết nhận dạng nếu chia sẻ"
        ),
        correctIndex = 2,
        explanation = "Người gửi có thể không muốn lời nhắn được công khai. Hãy xin phép và kiểm tra cả ảnh đại diện, tên nhóm cùng các chi tiết nhận dạng."
    ),
    QuizQuestion(
        id = 38,
        title = "Biểu mẫu đăng ký câu lạc bộ",
        situationText = "Form tham gia câu lạc bộ yêu cầu tải căn cước dù mục đích là chọn ca sinh hoạt. Bạn làm gì?",
        options = listOf(
            "Tải ảnh giấy tờ có đủ hai mặt để hồ sơ được duyệt nhanh",
            "Gửi ảnh qua tin nhắn riêng cho quản trị viên để tránh form",
            "Hỏi ban tổ chức vì sao cần và đề nghị dùng thông tin ít nhạy cảm hơn"
        ),
        correctIndex = 2,
        explanation = "Đổi kênh gửi không làm giảm lượng dữ liệu bị thu thập. Hãy xác minh tổ chức và chỉ cung cấp dữ liệu cần thiết cho việc đăng ký."
    ),
    QuizQuestion(
        id = 39,
        title = "Tìm bạn cùng sở thích",
        situationText = "Người quen qua game hỏi địa chỉ nhà để gửi quà và muốn giữ bí mật với gia đình. Bạn xử lý thế nào?",
        options = listOf(
            "Cho địa chỉ nhà người thân thay thế",
            "Giữ kín địa chỉ và trao đổi với người lớn tin cậy",
            "Gửi vị trí gần nhà và hẹn lấy quà một mình"
        ),
        correctIndex = 1,
        explanation = "Địa chỉ người thân cũng là dữ liệu riêng tư. Yêu cầu giữ bí mật là lý do để dừng và tìm người hỗ trợ."
    ),
    QuizQuestion(
        id = 40,
        title = "Ảnh kỷ yếu và vị trí",
        situationText = "Bạn đăng ảnh kỷ yếu và nhận ra bài đăng tự gắn vị trí, còn tệp ảnh có thể chứa dữ liệu vị trí. Bạn làm gì?",
        options = listOf(
            "Chỉ đổi tên tệp để loại bỏ thông tin vị trí",
            "Bỏ thẻ vị trí và xuất bản sao đã xóa thông tin vị trí nếu cần chia sẻ",
            "Chỉ tắt GPS sau khi đã đăng ảnh"
        ),
        correctIndex = 1,
        explanation = "Thẻ vị trí của bài đăng và dữ liệu trong tệp là hai nơi khác nhau. Kiểm tra cả bản sẽ đăng lẫn cài đặt vị trí."
    ),
    QuizQuestion(
        id = 41,
        title = "Tài liệu nhập vào chatbot",
        situationText = "Bạn muốn AI tóm tắt bảng điểm có họ tên và thông tin của cả lớp. Cách nào hợp lý?",
        options = listOf(
            "Tải nguyên bảng vì cuộc chat không hiện công khai",
            "Đổi tên tệp rồi tải lên vì tên học sinh nằm trong bảng",
            "Chỉ dùng dữ liệu đã bỏ thông tin nhận dạng và theo quy định của trường"
        ),
        correctIndex = 2,
        explanation = "Tên tệp không che dữ liệu bên trong. Xóa những cột không cần hoặc dùng ví dụ giả nếu chỉ muốn thử cách tóm tắt."
    ),
    QuizQuestion(
        id = 42,
        title = "Quyền truy cập thư mục nhóm",
        situationText = "Một thành viên đã rời dự án nhưng vẫn có quyền sửa toàn bộ thư mục. Bạn làm gì?",
        options = listOf(
            "Đổi tên thư mục rồi gửi tên mới cho nhóm",
            "Rà danh sách người có quyền và thu hồi những quyền không còn cần",
            "Yêu cầu thành viên đừng sửa nhưng giữ nguyên quyền"
        ),
        correctIndex = 1,
        explanation = "Đổi tên thư mục thường không đổi quyền. Kiểm tra cả quyền cấp trực tiếp và quyền qua link hoặc nhóm chia sẻ."
    ),
    QuizQuestion(
        id = 43,
        title = "Nhìn thấy người khác bị công kích",
        situationText = "Trong nhóm lớp, nhiều người bình luận xúc phạm một bạn. Bạn muốn giúp giảm tổn thương. Làm gì?",
        options = listOf(
            "Tranh cãi công khai và lặp lại từng lời xúc phạm",
            "Nhắn riêng hỏi bạn ấy cần gì và báo cáo nội dung theo quy định nhóm hoặc trường",
            "Chụp bài đăng rồi gửi sang nhóm khác để kêu gọi phản đối"
        ),
        correctIndex = 1,
        explanation = "Hỗ trợ riêng giúp người bị nhắm tới giữ quyền quyết định. Việc đăng lại có thể kéo thêm người vào cuộc công kích."
    ),
    QuizQuestion(
        id = 44,
        title = "Tài khoản mạo danh bạn",
        situationText = "Một tài khoản dùng ảnh của bạn và nhắn mượn tiền người quen. Bạn nên ưu tiên việc nào?",
        options = listOf(
            "Lưu URL và báo cáo mạo danh, cảnh báo người quen qua tài khoản thật",
            "Đăng công khai danh sách người từng bị nhắn cùng số điện thoại",
            "Nhắn cho tài khoản mạo danh mật khẩu để chứng minh mình là chủ ảnh"
        ),
        correctIndex = 0,
        explanation = "Báo cáo tài khoản và cảnh báo qua kênh thật giúp người quen dừng chuyển tiền. Lưu bằng chứng cần thiết và tránh phát tán dữ liệu cá nhân."
    ),
    QuizQuestion(
        id = 45,
        title = "Lời rủ gặp bí mật",
        situationText = "Người lớn quen qua mạng rủ bạn gặp một mình, bảo đừng nói với ai và liên tục nhắn dù bạn từ chối. Bạn làm gì?",
        options = listOf(
            "Dừng liên lạc, báo cáo tài khoản và kể với người lớn tin cậy",
            "Đồng ý gặp ban ngày nhưng vẫn giữ kín",
            "Tiếp tục trò chuyện để đoán xem họ có ý tốt không"
        ),
        correctIndex = 0,
        explanation = "Bạn không cần tự xác minh ý định của họ. Dừng tương tác, giữ bằng chứng ở nơi riêng tư và nhờ một người lớn hỗ trợ."
    ),
    QuizQuestion(
        id = 46,
        title = "Tranh cãi bị đẩy đi xa",
        situationText = "Bạn đang bực vì bị nói sai trong nhóm và muốn đăng bài nêu tên người kia. Cách nào giúp giải quyết hơn?",
        options = listOf(
            "Đăng ngay rồi xóa khi đã bình tĩnh",
            "Rủ bạn bè vào bình luận để gây sức ép",
            "Tạm dừng, ghi lại vấn đề và trao đổi riêng hoặc nhờ người điều phối"
        ),
        correctIndex = 2,
        explanation = "Tạm dừng giúp bạn tránh đăng điều khó rút lại. Một cuộc trao đổi riêng hoặc có người điều phối thường dễ tập trung vào việc cần giải quyết."
    ),
    QuizQuestion(
        id = 47,
        title = "Bạn nhắn tín hiệu cầu cứu",
        situationText = "Một người bạn nhắn rằng họ đang bị đe dọa trên mạng và sợ phải xử lý một mình. Bạn phản hồi thế nào?",
        options = listOf(
            "Lắng nghe, hỏi họ cần gì và giúp liên hệ người lớn tin cậy nếu có nguy cơ",
            "Hứa giữ kín mọi chuyện dù họ đang gặp nguy hiểm",
            "Tự vào nhắn cho người đe dọa để thương lượng"
        ),
        correctIndex = 0,
        explanation = "Bạn có thể ở bên người bạn và giúp họ tìm hỗ trợ. Nếu nguy cơ đang xảy ra, ưu tiên an toàn thay vì đối đầu hoặc giữ bí mật."
    ),
    QuizQuestion(
        id = 48,
        title = "Tin cũ đăng lại",
        situationText = "Bài đăng nói trường nghỉ học ngày mai. Ảnh thông báo nhìn thật nhưng không thấy năm. Bạn kiểm tra thế nào?",
        options = listOf(
            "Tin nếu ảnh có dấu đỏ và tên hiệu trưởng",
            "Chia sẻ trước rồi chờ nhóm lớp kiểm tra hộ",
            "Tìm thông báo có ngày đầy đủ trên kênh trường và hỏi giáo viên nếu chưa rõ"
        ),
        correctIndex = 2,
        explanation = "Ảnh thật vẫn có thể đến từ năm khác. Đối chiếu ngày, lớp áp dụng và kênh đăng chính thức để xác minh."
    ),
    QuizQuestion(
        id = 49,
        title = "Tiêu đề khác nội dung",
        situationText = "Một tiêu đề khẳng định toàn bộ học sinh bị cấm dùng điện thoại. Nội dung bài chỉ nói một lớp đang thử quy định. Bạn nên làm gì?",
        options = listOf(
            "Chia sẻ tiêu đề vì nhiều trang đã đăng lại",
            "Chỉ nhìn ngày xuất bản gần đây rồi coi là áp dụng toàn trường",
            "Đọc văn bản gốc và nêu đúng phạm vi nếu cần chia sẻ"
        ),
        correctIndex = 2,
        explanation = "Tiêu đề có thể mở rộng kết luận quá mức. Văn bản gốc cho biết ai chịu tác động, trong thời gian nào và với điều kiện gì."
    ),
    QuizQuestion(
        id = 50,
        title = "Ảnh thiên tai không rõ nguồn",
        situationText = "Một ảnh ngập lụt được chia sẻ với chú thích rằng ảnh chụp sáng nay tại địa phương. Bạn muốn xác minh. Bước nào hữu ích?",
        options = listOf(
            "Dựa vào số lượt thích để đánh giá độ tin cậy",
            "Đoán địa điểm qua màu nước rồi chia sẻ",
            "Tìm ảnh ngược và đối chiếu kết quả với nguồn địa phương có ngày giờ rõ"
        ),
        correctIndex = 2,
        explanation = "Tìm ảnh ngược có thể cho thấy ảnh cũ hoặc ảnh từ nơi khác. Nguồn địa phương giúp kiểm tra thông tin hiện tại."
    ),
    QuizQuestion(
        id = 51,
        title = "Trích dẫn do AI tạo",
        situationText = "Chatbot gợi ý một câu trích dẫn cho bài thuyết trình, kèm tên sách nhưng không có trang. Bạn làm gì?",
        options = listOf(
            "Yêu cầu chatbot xác nhận lần nữa rồi trích dẫn",
            "Chép lại và ghi nguồn là chatbot để coi là đã xác minh",
            "Tìm bản gốc để kiểm tra nguyên văn và nguồn trước khi trích dẫn"
        ),
        correctIndex = 2,
        explanation = "Chatbot có thể tạo tên sách hoặc câu trích nghe hợp lý. Chỉ dùng như trích dẫn khi bạn tìm thấy nó trong nguồn gốc."
    ),
    QuizQuestion(
        id = 52,
        title = "Quảng cáo gắn nhãn tin tức",
        situationText = "Một bài giống bản tin khuyên mua một khóa học và có link nhận hoa hồng. Bạn đánh giá thế nào?",
        options = listOf(
            "Kiểm tra nhãn quảng cáo và tìm đánh giá độc lập về khóa học",
            "Tin bài vì được trình bày theo dạng phỏng vấn",
            "Dùng số lượng bình luận tích cực làm căn cứ duy nhất"
        ),
        correctIndex = 0,
        explanation = "Link nhận hoa hồng cho thấy tác giả có lợi ích tài chính. So sánh thông tin từ các nguồn độc lập trước khi trả tiền."
    ),
    QuizQuestion(
        id = 53,
        title = "Ảnh bị nghi do AI",
        situationText = "Một công cụ chấm một ảnh là 85 phần trăm có dấu hiệu AI. Bạn có thể kết luận gì?",
        options = listOf(
            "Khẳng định ảnh do AI tạo và nêu tên người đăng",
            "Bỏ qua nguồn ảnh vì đã có điểm số cụ thể",
            "Dùng điểm làm tín hiệu để kiểm tra thêm nguồn và ngữ cảnh"
        ),
        correctIndex = 2,
        explanation = "Điểm sàng lọc có thể sai. Kết hợp thông tin về người đăng, bản gốc và bối cảnh trước khi kết luận hoặc cáo buộc."
    ),
    QuizQuestion(
        id = 54,
        title = "Tệp giọng nói cắt đoạn",
        situationText = "Một đoạn ghi âm ngắn lan truyền để chứng minh giáo viên nói một câu gây sốc. Bạn cần làm gì để đánh giá công bằng?",
        options = listOf(
            "Tìm bản đầy đủ và nguồn ghi âm trước khi kết luận",
            "Tin ngay nếu nghe giống giọng giáo viên",
            "Chia sẻ bản ngắn rồi đợi người khác tìm bản đầy đủ"
        ),
        correctIndex = 0,
        explanation = "Đoạn trích có thể bỏ mất câu hỏi, giọng điệu hoặc phần giải thích. Nguồn và bối cảnh quan trọng hơn cảm giác giọng nói quen thuộc."
    ),
    QuizQuestion(
        id = 55,
        title = "Lỡ bấm link đáng ngờ",
        situationText = "Bạn mở một link trong tin nhắn, chưa nhập dữ liệu và chưa tải tệp. Bước phù hợp nhất là gì?",
        options = listOf(
            "Xóa lịch sử rồi quay lại trang để tìm người gửi",
            "Nhập email phụ để xem trang thực sự làm gì",
            "Đóng trang, không cấp quyền và kiểm tra xem có tệp tải hoặc cảnh báo nào không"
        ),
        correctIndex = 2,
        explanation = "Chỉ mở một trang không đồng nghĩa đã lộ mật khẩu. Dừng tương tác và kiểm tra tải xuống hoặc quyền đã cấp để biết có cần xử lý thêm."
    ),
    QuizQuestion(
        id = 56,
        title = "Đã nhập thông tin thẻ",
        situationText = "Bạn vừa nhập thông tin thẻ vào trang giao hàng giả. Bạn nên làm gì ngay?",
        options = listOf(
            "Xóa tin nhắn rồi chờ thấy giao dịch lạ mới báo",
            "Khóa thẻ nếu có thể và liên hệ ngân hàng qua kênh chính thức",
            "Gọi số hỗ trợ ghi trên chính trang đã nhập thẻ"
        ),
        correctIndex = 1,
        explanation = "Báo sớm có thể giúp hạn chế giao dịch tiếp theo. Dùng app, số trên thẻ hoặc website ngân hàng để liên hệ."
    ),
    QuizQuestion(
        id = 57,
        title = "Tài khoản gửi tin nhắn lạ",
        situationText = "Người quen báo tài khoản bạn gửi link mà bạn không hề nhắn. Bạn vẫn đăng nhập được. Bạn nên làm gì?",
        options = listOf(
            "Đổi mật khẩu từ máy tin cậy, thoát phiên lạ và báo người đã nhận tin",
            "Xóa các tin đã gửi rồi giữ nguyên mật khẩu",
            "Đăng nhập từ thêm một thiết bị để xem tin nhắn có đồng bộ không"
        ),
        correctIndex = 0,
        explanation = "Xóa tin không chặn được người đang có phiên đăng nhập. Kiểm tra thêm phương thức khôi phục và ứng dụng kết nối sau khi đổi mật khẩu."
    ),
    QuizQuestion(
        id = 58,
        title = "Báo cáo có thông tin riêng",
        situationText = "Bạn cần gửi bằng chứng một trang lừa đảo, nhưng ảnh chụp có cả số điện thoại bạn và thông tin người khác. Bạn gửi thế nào?",
        options = listOf(
            "Giữ bản gốc riêng và che phần không liên quan trong bản gửi",
            "Đăng bản gốc công khai để người khác kiểm chứng",
            "Chỉ làm mờ tên tệp ảnh rồi gửi nguyên ảnh"
        ),
        correctIndex = 0,
        explanation = "Báo cáo hiệu quả cần thông tin liên quan như URL và nội dung lừa đảo. Bản đã che giúp tránh lộ dữ liệu không cần thiết."
    ),
    QuizQuestion(
        id = 59,
        title = "Máy hiện tệp bị khóa",
        situationText = "Máy tính dùng chung bỗng hiện thông báo đòi tiền và nhiều tệp không mở được. Bạn nên làm gì?",
        options = listOf(
            "Ngắt kết nối mạng nếu có thể và báo ngay cho người phụ trách thiết bị",
            "Cắm USB dự phòng vào để thử sao chép các tệp bị khóa",
            "Chuyển tiền trước khi hết giờ rồi báo cho người phụ trách"
        ),
        correctIndex = 0,
        explanation = "Ngắt mạng có thể hạn chế lây lan. Đừng cắm thiết bị sao lưu vào máy đang nghi nhiễm và để người phụ trách đánh giá."
    ),
    QuizQuestion(
        id = 60,
        title = "Quyền nhắn tin đã cấp nhầm",
        situationText = "Bạn vừa cấp quyền đọc SMS cho ứng dụng lạ rồi nhận ra yêu cầu không cần thiết. Bạn nên làm gì?",
        options = listOf(
            "Chỉ xóa biểu tượng khỏi màn hình để app không chạy",
            "Thu hồi quyền, gỡ ứng dụng và xem lại hoạt động tài khoản liên quan",
            "Giữ app và tắt thông báo SMS đến"
        ),
        correctIndex = 1,
        explanation = "Ẩn biểu tượng hoặc tắt thông báo không thu hồi quyền. Kiểm tra các quyền nhạy cảm khác đã cấp và liên hệ dịch vụ nếu thấy giao dịch hay đăng nhập lạ."
    )
)
