// Adicione um ouvinte de eventos aos botões de exclusão
document.querySelectorAll('.excluir').forEach(function(button) {
    button.addEventListener('click', function() {
        event.preventDefault();
        if (confirm('Confirma a exclusão?')) {
            const row = this.closest('tr'); // Obtém a linha atual da tabela
            const pacienteId = this.dataset.pacienteId;

            // Realize a chamada AJAX para excluir o recurso
            fetch(`/pacientes/excluir/${pacienteId}`, {
                method: 'DELETE',
                headers: {
                    'Content-Type': 'application/json'
                },
            })
            .then(response => {
                if (response.ok) {
                    // A exclusão foi bem-sucedida
                    console.log('Paciente excluído com sucesso.');

                    // Remove a linha da tabela após a exclusão
                    row.remove();
                } else {
                    // A solicitação DELETE falhou
                    console.error('Erro ao excluir paciente.');
                }
            })
            .catch(error => {
                // Lidar com erros de rede ou outros erros
                console.error('Erro de rede:', error);
            });
        }
    });
});
