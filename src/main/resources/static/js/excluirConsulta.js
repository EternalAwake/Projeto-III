// Adicione um ouvinte de eventos aos botões de exclusão
document.querySelectorAll('.excluir').forEach(function(button) {
    button.addEventListener('click', function() {
        event.preventDefault();
        if (confirm('Confirma a exclusão?')) {
            const row = this.closest('tr'); // Obtém a linha atual da tabela
            const consultaId = this.dataset.consultaId;

            // Realize a chamada AJAX para excluir o recurso
            fetch(`/consultas/excluir/${consultaId}`, {
                method: 'DELETE',
                headers: {
                    'Content-Type': 'application/json'
                },
            })
            .then(response => {
                if (response.ok) {
                    // A exclusão foi bem-sucedida
                    console.log('Consulta excluído com sucesso.');

                    // Remove a linha da tabela após a exclusão
                    row.remove();
                } else {
                    // A solicitação DELETE falhou
                    console.error('Erro ao excluir consulta.');
                }
            })
            .catch(error => {
                // Lidar com erros de rede ou outros erros
                console.error('Erro de rede:', error);
            });
        }
    });
});
