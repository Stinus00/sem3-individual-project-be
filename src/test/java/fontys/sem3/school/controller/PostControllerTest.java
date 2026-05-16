package fontys.sem3.school.controller;

import fontys.sem3.school.business.PostService;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.util.MimeTypeUtils.APPLICATION_JSON_VALUE;

@SpringBootTest
@ActiveProfiles("test")
@AutoConfigureMockMvc
class PostControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	PostService postService;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this);  // Initialize the mocks
	}

	@Test
	void testGetPostById_shouldReturn200Code_whenPostFound() throws Exception {

		Post post = Post.builder()
				.title("TestTitle")
				.content("TestContent")
				.user(getUserDTO())
				.likes(new ArrayList<>())
				.tags(new ArrayList<>())
				.id(20L)
				.build();
		when(postService.getPostById(20L)).thenReturn(post);

		mockMvc.perform(get("/posts/20"))
				.andDo(print())
				.andExpect(status().isOk())
				.andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
				.andExpect(content().json("""
                            {"id":20,"user":{"id":1,"userName":"test123","email":"test@123.nl", "role": [], "likedPostIds":[]},"title":"TestTitle","content":"TestContent", "tags": [], "likes": [], "image": null}
                        """));

		verify(postService).getPostById(20L);

	}

	@Test
	void testGetAllPosts_shouldReturn200Code_whenPostFound() throws Exception
	{
		List<Post> responseDTO = new ArrayList<>();
		responseDTO.add(Post.builder()
				.title("TestTitle")
				.content("TestContent")
				.user(getUserDTO())
				.likes(new ArrayList<>())
				.tags(new ArrayList<>())
				.id(20L)
				.build());
		responseDTO.add(Post.builder()
				.title("TestTitle2")
				.content("TestContent2")
				.user(getUserDTO())
				.likes(new ArrayList<>())
				.tags(new ArrayList<>())
				.id(30L)
				.build());
		when(postService.getPosts()).thenReturn(responseDTO);

		mockMvc.perform(get("/posts"))
				.andDo(print())
				.andExpect(status().isOk())
				.andExpect(header().string("Content-Type", APPLICATION_JSON_VALUE))
				.andExpect(content().json("""
                            [{"id":20,"user":{"id":1,"userName":"test123","email":"test@123.nl","role":[],"likedPostIds":[]},"title":"TestTitle","content":"TestContent","tags":[],"likes":[],"image":null},{"id":30,"user":{"id":1,"userName":"test123","email":"test@123.nl","role":[],"likedPostIds":[]},"title":"TestTitle2","content":"TestContent2","tags":[],"likes":[],"image":null}]
                        """));

		verify(postService).getPosts();
	}

	private User getUserDTO() {
		return User.builder()
				.id(1L)
				.userName("test123")
				.email("test@123.nl")
				.likes(Set.of())
				.roles(Set.of())
				.build();
	}
}
