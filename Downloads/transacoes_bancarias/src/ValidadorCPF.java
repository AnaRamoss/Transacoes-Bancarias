public class ValidadorCPF {

        public static boolean isCPF(String CPF) {
            // Remover caracteres não numéricos
            CPF = CPF.replaceAll("[^0-9]", "");

            // Verificar se o CPF tem 11 dígitos
            if (CPF.length() != 11) {
                return false;
            }

            // Verificar se todos os dígitos são iguais
            if (CPF.matches("(\\d)\\1{10}")) {
                return false;
            }

            // Calcular o primeiro dígito verificador
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (CPF.charAt(i) - '0') * (10 - i);
            }
            int primeiroDigitoVerificador = 11 - (soma % 11);
            if (primeiroDigitoVerificador >= 10) {
                primeiroDigitoVerificador = 0;
            }

            // Calcular o segundo dígito verificador
            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += (CPF.charAt(i) - '0') * (11 - i);
            }
            int segundoDigitoVerificador = 11 - (soma % 11);
            if (segundoDigitoVerificador >= 10) {
                segundoDigitoVerificador = 0;
            }

            // Verificar se os dígitos verificadores são iguais aos informados
            return (primeiroDigitoVerificador == (CPF.charAt(9) - '0')) &&
                    (segundoDigitoVerificador == (CPF.charAt(10) - '0'));
        }

        public static void main(String[] args) {
            String cpf = "123.456.789-09";
            if (isCPF(cpf)) {
                System.out.println("CPF válido");
            } else {
                System.out.println("CPF inválido");
            }
        }
}


