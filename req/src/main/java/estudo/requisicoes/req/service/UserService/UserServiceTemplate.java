package estudo.requisicoes.req.service.UserService;

import estudo.requisicoes.req.dtos.UserDTO;
import estudo.requisicoes.req.exception.ExternalApiException;
import estudo.requisicoes.req.exception.PageNotFoundException;
import estudo.requisicoes.req.exception.SearchEmailException;
import estudo.requisicoes.req.exception.UserNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceTemplate {
    private final RestTemplate restTemplate;

    public UserDTO getByID(Long id){
        try {
            return restTemplate.getForObject("/users/{id}", UserDTO.class, id);
        } catch (HttpClientErrorException e) {
            throw new UserNotFoundException(id);
        }
    }

    public List<UserDTO> getList(int page, int limit){
        try {
            UserDTO[] users = restTemplate.getForObject(
                    "/users?_page={page}&_limit={limit}", UserDTO[].class, page, limit);

            if (users == null || users.length == 0) {
                throw new PageNotFoundException(page, limit);
            }
            return List.of(users);

        } catch (RestClientException e) {
            throw new ExternalApiException("Erro servidor: "+e.getMessage());
        }
    }
}
