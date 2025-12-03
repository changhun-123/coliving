@CrossOrigin(origins = "http://localhost:3000")  // ← 중요!!
@RestController
@RequestMapping("/api")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        try {
            Long memberId = Long.parseLong(request.getUserId());

            Member member = memberService.login(memberId, request.getPassword());

            if (member == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body("아이디 또는 비밀번호가 잘못되었습니다.");
            }

            LoginResponse response = new LoginResponse(
                    member.getMemberId().toString(),
                    member.getName(),
                    member.getMemberType()
            );

            return ResponseEntity.ok(response);

        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest()
                    .body("userId는 숫자여야 합니다.");
        }
    }
}
