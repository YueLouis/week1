package com.example.portfoliotin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Divider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun AboutScreen() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Title
            Text(
                text = "About me",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(18.dp))

            // Quote
            Text(
                text = "“Committed to becoming the best version of myself through constant effort.”",
                style = MaterialTheme.typography.titleMedium,
                fontStyle = FontStyle.Italic,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.85f),
                textAlign = TextAlign.Start
            )

            Spacer(Modifier.height(16.dp))
            Divider(thickness = 1.dp, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.08f))
            Spacer(Modifier.height(16.dp))

            // Section heading
            Text(
                text = "Lời mở đầu",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(Modifier.height(12.dp))

            Para(
                "Xin chào!\n\n" +
                        "Mình là Nguyễn Trọng Tín, sinh ngày 18/01/2005, hiện là sinh viên tại Trường Đại học Sư phạm Kỹ thuật thành phố Hồ Chí Minh, chuyên ngành An Toàn Thông Tin, mã số sinh viên 23162102.\n\n" +
                        "Từ khi còn học phổ thông, mình có niềm đam mê đặc biệt với công nghệ, kỹ thuật và cách mà máy móc, phần mềm có thể thay đổi cuộc sống hàng ngày. Đó cũng là lý do mình chọn theo đuổi lĩnh vực kỹ thuật – một môi trường luôn đổi mới và đầy thử thách.\n\n" +
                        "Trong quá trình học tập tại đại học, mình không ngừng trau dồi kỹ năng cả về lý thuyết lẫn thực hành. Mình đặc biệt yêu thích việc tiếp cận các công nghệ mới, tham gia làm các dự án thực tế và làm việc nhóm để phát triển các giải pháp sáng tạo. Bên cạnh đó, mình cũng đang rèn luyện các kỹ năng mềm như thuyết trình, tư duy phản biện, và kỹ năng tự học – những yếu tố rất cần thiết trong thời đại công nghệ phát triển nhanh chóng như hiện nay.\n\n" +
                        "Mục tiêu của mình trong 3–5 năm tới là trở thành một kỹ thuật viên, có chuyên môn vững vàng, đủ khả năng tham gia vào các dự án lớn và tạo ra những sản phẩm có giá trị thực tiễn. Mình cũng rất quan tâm đến việc chia sẻ kiến thức, học hỏi từ cộng đồng, và không ngừng phát triển bản thân trên hành trình sự nghiệp.\n\n" +
                        "Hiện tại, mình đang tìm kiếm các cơ hội thực tập, cộng tác hoặc tham gia dự án để tích lũy thêm kinh nghiệm, nâng cao kỹ năng chuyên môn và xây dựng định hướng nghề nghiệp rõ ràng hơn cho tương lai."
            )

            Spacer(Modifier.height(28.dp))
        }
    }
}

// Helper paragraph composable để đồng nhất style/lineHeight
@Composable
private fun Para(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onBackground,
        lineHeight = MaterialTheme.typography.bodyLarge.lineHeight * 1.2f
    )
}
